import java.util.ArrayList;
import java.util.List;

public class Meal {
    private final Item mainDish;
    private final Item sideDish;
    private final Item drink;
    private final Burger burger;

    public Meal() {
        mainDish = new Item("Pork", "Main dish", 10.0);
        sideDish = new Item("Salad", "Side dish", 5.0);
        drink = new Item("Coffee", "Hot drink", 2.0);
        burger = new Burger("burger", "Main dish", 22.0);
    }

    public double getTotalPrice() {
        return mainDish.price + sideDish.price + drink.price + burger.getPrice();
    }

    public Burger getBurger() {
        return burger;
    }

    public void addToppingsToBurger(String... toppingNames) {
        for (String toppingName : toppingNames) {
            double toppingPrice = switch (toppingName.toLowerCase()) {
                case "extra meat", "tomato" -> 1.0;
                case "cheese" -> 1.0;
                case "bacon" -> 2.0;
                default -> 0.0;
            };
            burger.addTopping(toppingName, toppingPrice);
        }
    }

    @Override
    public String toString() {
        return String.format(
                "%s%n%s%n%s%n%s%n%25s%.2f",
                mainDish, sideDish, drink, burger,
                "Total price: ", getTotalPrice()
        );
    }

    private class Item {
        private final String name;
        private final String type;
        private final double price;

        public Item(String name, String type, double price) {
            this.name = name;
            this.type = type;
            this.price = price;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "%10s%15s %.2f".formatted(type, name, price);
        }
    }

    private class Burger extends Item {
        private final List<Item> toppings;

        public Burger(String name,String type, double price) {
            super(name, type, price);
            this.toppings = new ArrayList<>();
        }

        public void addTopping(String toppingName, double toppingPrice) {
            toppings.add(new Item(toppingName, "Topping", toppingPrice));
        }
        @Override
        public double getPrice() {
            double toppingsTotal = 0.0;
            for (Item topping : toppings) {
                toppingsTotal += topping.getPrice();
            }
            return super.getPrice() + toppingsTotal;        }

        @Override
        public String toString() {
            String toppingsList = toppings.isEmpty() ? "" :
                    "\nToppings: " + String.join(", ",
                            toppings.stream()
                                    .map(t -> t.name + " " + t.getPrice())
                                    .toList());

            return super.toString() + toppingsList;
        }
    }
}
