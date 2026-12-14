import java.util.ArrayList;
import java.util.HashMap;

public class GroceryListManager {

    private ArrayList<String> groceryList = new ArrayList<>();
    private HashMap<String, Double> costs = new HashMap<>();
    private HashMap<String, String> categories = new HashMap<>();
    private HashMap<String, Integer> quantities = new HashMap<>();

    public void addItem(String item) {
        groceryList.add(item);
    }

    public void removeItem(String item) {
        groceryList.remove(item);
        costs.remove(item);
        categories.remove(item);
        quantities.remove(item);
    }

    public void displayList() {
        for (int i = 0; i < groceryList.size(); i++) {
            System.out.println((i + 1) + ". " + groceryList.get(i));
        }
    }

    public boolean checkItem(String item) {
        return groceryList.contains(item);
    }

    public void addItem(String item, double cost) {
        if (!groceryList.contains(item)) {
            groceryList.add(item);
        }
        costs.put(item, cost);
    }

    public double calculateTotalCost() {
        double total = 0;

        for (String item : groceryList) {
            double cost = costs.getOrDefault(item, 0.0);
            int quantity = quantities.getOrDefault(item, 1);

            total += cost * quantity;
        }

        return total;
    }

    public void addItem(String item, double cost, String category) {
        addItem(item, cost);
        categories.put(item, category);
    }

    public void displayByCategory(String category) {
        for (String item : groceryList) {
            if (category.equals(categories.get(item))) {
                System.out.println(item);
            }
        }
    }

    public void addItem(String item, double cost, String category, int quantity) {
        addItem(item, cost, category);
        quantities.put(item, quantity);
    }

    public void updateQuantity(String item, int newQuantity) {
        if (groceryList.contains(item)) {
            quantities.put(item, newQuantity);
        }
    }

    public void displayAvailableItems() {
        for (String item : groceryList) {
            if (quantities.getOrDefault(item, 0) > 0) {
                System.out.println(item + ": " + quantities.get(item));
            }
        }
    }

    public static void main(String[] args) {

        GroceryListManager manager = new GroceryListManager();

        manager.addItem("Apples", 2.50, "Fruits", 3);
        manager.addItem("Milk", 1.50, "Dairy", 2);
        manager.addItem("Bread", 3.00, "Bakery", 1);

        System.out.println("Grocery List:");
        manager.displayList();
        System.out.println("\nItems in Fruits category:");
        manager.displayByCategory("Fruits");
        System.out.println("\nIs \"Milk\" in the grocery list? "
                + manager.checkItem("Milk"));

        System.out.println("\nRemoving \"Milk\" from the list...");
        manager.removeItem("Milk");

        System.out.println("\nUpdated Grocery List:");
        manager.displayList();
        System.out.println("Total cost: " + manager.calculateTotalCost());
        System.out.println("\nAvailable items:");
        manager.displayAvailableItems();

        manager.updateQuantity("Apples", 5);

        System.out.println("\nAfter updating quantity:");
        manager.displayAvailableItems();
        System.out.println("Updated total cost: "
                + manager.calculateTotalCost());
    }
}