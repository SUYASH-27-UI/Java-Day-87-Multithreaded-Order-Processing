
import java.util.*;
import java.util.concurrent.*;

class Order implements Callable<String> {
    private int orderId;
    private String product;
    private int quantity;

    private ConcurrentHashMap<String, Integer> inventory;

    public Order(int orderId, String product, int quantity,
                 ConcurrentHashMap<String, Integer> inventory) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.inventory = inventory;
    }

    @Override
    public String call() {
        final boolean[] approved = {false};

        inventory.compute(product, (key, stock) -> {
            if (stock != null && stock >= quantity) {
                approved[0] = true;
                return stock - quantity;
            }
            return stock;
        });

        if (approved[0]) {
            return "Order " + orderId + " SUCCESS: "
                    + quantity + " " + product + " processed.";
        }

        return "Order " + orderId + " FAILED: Insufficient stock.";
    }
}

public class Main {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> inventory =
                new ConcurrentHashMap<>();

        inventory.put("Laptop", 5);
        inventory.put("Mouse", 10);
        inventory.put("Keyboard", 4);

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        List<Future<String>> results = new ArrayList<>();

        results.add(executor.submit(
                new Order(101, "Laptop", 2, inventory)));

        results.add(executor.submit(
                new Order(102, "Mouse", 3, inventory)));

        results.add(executor.submit(
                new Order(103, "Keyboard", 6, inventory)));

        results.add(executor.submit(
                new Order(104, "Laptop", 3, inventory)));

        System.out.println("===== ORDER PROCESSING =====");

        for (Future<String> result : results) {
            try {
                System.out.println(result.get());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Processing interrupted.");
                break;
            } catch (ExecutionException e) {
                System.out.println("Order processing error: "
                        + e.getCause().getMessage());
            }
        }

        executor.shutdown();

        System.out.println("\n===== REMAINING STOCK =====");

        for (String product : inventory.keySet()) {
            System.out.println(product + ": "
                    + inventory.get(product));
        }
    }
}
