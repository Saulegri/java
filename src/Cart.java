import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final String id;
    private final Map<Product, Integer> products;
    private final Date date;
    private final String type;

    public Cart(String id, String type, Date date) {
        this.id = id;
        this.products = new HashMap<>();
        this.type = type;
        this.date = date;
    }

    public String getId() { return id; }
    public Map<Product, Integer> getProducts() { return products; }
    public Date getDate() { return date; }
    public String getType() { return type; }

    public void addItem(Product product, int quantity) {
        products.put(product, products.getOrDefault(product, 0) + quantity);
    }

    public void removeItem(Product product, int quantity) {
        if (products.containsKey(product)) {
            int currentQty = products.get(product);
            if (currentQty <= quantity) {
                products.remove(product);
            } else {
                products.put(product, currentQty - quantity);
            }
        }
    }

    public void printSalesSlip(Map<Product, InventoryItem> inventory) {
        System.out.println("Sales Slip for Cart " + id + "  on " + date);
        double total = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            Product product = entry.getKey();
            int qty = entry.getValue();
            double price = inventory.get(product).getSalesPrice();
            double subtotal = qty * price;
            total += subtotal;
            System.out.println(product.getName() + " x" + qty + " @ " + price + " = " + subtotal + "Eur");
        }
        System.out.println("Total:" + total + "Eur");
    }
}