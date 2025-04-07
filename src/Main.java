import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.UnaryOperator;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Bob", "Anna", "Lina", "Eve", "Saule", "Arvo" , "Emma" , "Liga"};

        System.out.println("\nNames: " + Arrays.toString(names));

        List<UnaryOperator<String>> transformations = new ArrayList<>();
        transformations.add(String::toUpperCase);
        transformations.add(String::trim);

        Random random = new Random();
        transformations.add(name -> {
            char middleInitial = (char) ('A' + random.nextInt(26));
            return name + " " + middleInitial + ".";
        });

        transformations.add(name -> {
            String firstName = name.substring(0, name.indexOf(" "));
            String lastName = new StringBuilder(firstName).reverse().toString();
            return name + " " + lastName;
        });
        transformations.add(name -> (random.nextBoolean() ? "Mr. " : "Ms. ") + name);


        transformNames(names, transformations);
        System.out.println("\nTransformed names:");
        Arrays.asList(names).forEach(System.out::println);
    }

        public static void transformNames(String[] names, List<UnaryOperator<String>> transformations) {
            Arrays.setAll(names, i -> {
                String transformedName = names[i];
                for (UnaryOperator<String> transformation : transformations) {
                    transformedName = transformedName.transform(transformation);
                }
                return transformedName;
            });
        }
    }