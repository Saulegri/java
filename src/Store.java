import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Store {
    public final Map<Product, InventoryItem> inventory;
    public final List<Cart> carts;
    public final Map<String, List<Product>> aisleInventory;

    public Store() {
        this.inventory = new HashMap<>();
        this.carts = new ArrayList<>();
        this.aisleInventory = new HashMap<>();
    }

    public void addInventoryItem(InventoryItem item) {
        Product product = item.getProduct();
        inventory.put(product, item);
        aisleInventory.computeIfAbsent(product.getCategory(), k -> new ArrayList<>()).add(product);
    }

    public void manageStoreCarts() {
        Date currentDate = new Date();
        carts.removeIf(cart -> !cart.getDate().equals(currentDate));
    }

    public Cart checkOutCart(String id, String type, Date date) {
        Cart cart = new Cart(id, type, date);
        carts.add(cart);
        return cart;
    }

    public void abandonCart(Cart cart) {
        for (Map.Entry<Product, Integer> entry : cart.getProducts().entrySet()) {
            Product product = entry.getKey();
            int qty = entry.getValue();
            inventory.get(product).releaseItem(qty);
        }
        carts.remove(cart);
    }

}