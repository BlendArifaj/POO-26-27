package challenges.java_07;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class CafeOrders {
    public static void main(String[] args) {
        MenuItem tea = new MenuItem("Tea", 1.00);
        MenuItem coffee = new MenuItem("Coffee", 1.50);
        MenuItem mealDeal = new MenuItem("Meal deal (sandwich and drink)", 4.00);

        CafeOrder order = new CafeOrder();

        order.addItem(new OrderItem(tea));
        order.addItem(new DrinkWithExtras(coffee, 2));
        order.addItem(new OrderItem(mealDeal));
        order.printReceipt();

        System.out.println("\nRemoving the tea:");
        order.removeItem(1);
        order.printReceipt();

        System.out.println("\nOrdering a second coffee without extras:");
        order.addItem(new OrderItem(coffee));
        order.printReceipt();

        System.out.println("\nRemoving the coffee with extras:");
        order.removeItem(1);
        order.printReceipt();
    }
}

class CafeOrder {
    private final ArrayList<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public void removeItem(int itemNumber) {
        if (itemNumber < 1 || itemNumber > items.size()) {
            System.out.println("No item with that number.");
            return;
        }

        items.remove(itemNumber - 1);
    }

    public void printReceipt() {
        HashMap<MenuItem, Integer> quantities = new HashMap<>();
        double total = 0;
        System.out.println("Receipt");

        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            MenuItem product = item.getMenuItem();
            quantities.put(product, quantities.getOrDefault(product, 0) + 1);

            double price = item.calculatePrice();
            System.out.printf(Locale.ROOT, "%d. %s: %.2f euros%n",
                    i + 1, product.getName(), price);
            total += price;
        }

        System.out.printf(Locale.ROOT, "Total: %.2f euros%n", total);

        System.out.println("Product quantities:");
        for (Map.Entry<MenuItem, Integer> entry : quantities.entrySet()) {
            System.out.println(entry.getKey().getName() + " x" + entry.getValue());
        }
    }
}

class MenuItem {
    private final String name;
    private final double menuPrice;

    public MenuItem(String name, double menuPrice) {
        this.name = name;
        this.menuPrice = menuPrice;
    }

    public String getName() {
        return name;
    }

    public double getMenuPrice() {
        return menuPrice;
    }
}

class OrderItem {
    private final MenuItem menuItem;

    public OrderItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public double calculatePrice() {
        return menuItem.getMenuPrice();
    }
}

class DrinkWithExtras extends OrderItem {
    private final int extras;

    public DrinkWithExtras(MenuItem menuItem, int extras) {
        super(menuItem);
        this.extras = extras;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + extras * 0.50;
    }
}
