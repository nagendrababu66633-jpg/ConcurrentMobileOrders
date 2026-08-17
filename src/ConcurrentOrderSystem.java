import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConcurrentOrderSystem {

    // Shared inventory
    static int inventory = 100;

    // Order processing task
    static class OrderTask implements Runnable {

        private int userId;
        private int orderId;

        public OrderTask(int userId, int orderId) {
            this.userId = userId;
            this.orderId = orderId;
        }

        @Override
        public void run() {

            System.out.println(
                    "User " + userId +
                            " placed Order " + orderId);

            // 1. Order Validation
            System.out.println(
                    "Order " + orderId +
                            " - Validation started");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println(
                    "Order " + orderId +
                            " - Validation successful");

            // 2. Payment Simulation
            System.out.println(
                    "Order " + orderId +
                            " - Payment processing");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println(
                    "Order " + orderId +
                            " - Payment successful");

            // 3. Inventory Update
            synchronized (ConcurrentOrderSystem.class) {

                if (inventory > 0) {

                    inventory--;

                    System.out.println(
                            "Order " + orderId +
                                    " - Inventory updated");

                    System.out.println(
                            "Remaining inventory: "
                                    + inventory);

                } else {

                    System.out.println(
                            "Order " + orderId +
                                    " - Out of stock");

                    return;
                }
            }

            // 4. Order Confirmation
            System.out.println(
                    "Order " + orderId +
                            " - CONFIRMED");

            System.out.println(
                    "--------------------------------");
        }
    }

    public static void main(String[] args) {

        // Create thread pool
        ExecutorService executor =
                Executors.newFixedThreadPool(10);

        // Simulate 100 users
        for (int userId = 1; userId <= 100; userId++) {

            int orderId = userId;

            executor.submit(
                    new OrderTask(userId, orderId)
            );
        }

        // Stop accepting new tasks
        executor.shutdown();

        System.out.println(
                "100 users submitted their orders.");
    }
}