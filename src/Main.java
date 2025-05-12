import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        Product apple = new Product("A1", "Apple", "Lilo", "produce");
        Product milk = new Product("M1", "Milk", "Dvaro", "dairy");
        Product bread = new Product("V1", "Bread", "Biržų", "bake");

        store.addInventoryItem(new InventoryItem(apple, 100, 50, 20, 0.5));
        store.addInventoryItem(new InventoryItem(milk, 50, 30, 10, 2.0));
        store.addInventoryItem(new InventoryItem(bread, 10, 10, 9, 4.0));

        Cart cart = store.checkOutCart("C1", "online", new Date());

        store.inventory.get(apple).reserveItem(5);
        store.inventory.get(milk).reserveItem(2);
        store.inventory.get(bread).reserveItem(1);
        cart.addItem(apple, 5);
        cart.addItem(milk, 2);
        cart.addItem(bread, 1);

        cart.printSalesSlip(store.inventory);

        store.inventory.get(apple).sellItem(5);
        store.inventory.get(milk).sellItem(2);
        store.inventory.get(bread).sellItem(1);

    }
}