public class Main {
    public static void main(String[] args) {
        Meal meal = new Meal();
        meal.addToppingsToBurger("lettuce", "cheese", "bacon", "onion");
        System.out.println(meal);
    }
}
