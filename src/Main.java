import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Bob", "Anna", "Lina", "Eve", "Saule"};

        System.out.println("\nNames: " + Arrays.toString(names));
        Arrays.setAll(names, i -> names[i].toUpperCase());
        System.out.println("\nUppecase names: " + Arrays.toString(names));

        Random random = new Random();
        Arrays.setAll(names, i -> {
            char middleInitial = (char) ('A' + random.nextInt(26));
            return names[i] + " " + middleInitial + ".";
        });
        System.out.println("\nRandom middle initial:");
        Arrays.asList(names).forEach(name -> System.out.println(name));

        Arrays.setAll(names, i -> {
            String firstName = names[i].substring(0, names[i].indexOf(" "));
            String lastName = new StringBuilder(firstName).reverse().toString();
            return names[i] + " " + lastName;
        });
        System.out.println("\nLast name:");
        Arrays.asList(names).forEach(name -> System.out.println(name));

        List<String> namesList = new ArrayList<>(Arrays.asList(names));
        namesList.removeIf(name -> {
            String firstName = name.substring(0, name.indexOf(" "));
            String lastName = name.substring(name.lastIndexOf(" ") + 1);
            return firstName.equals(lastName);
        });
        System.out.println("\nRemoving names where last name equals first name:");
        namesList.forEach(name -> System.out.println(name));
    }
}