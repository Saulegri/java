import Employees.Employee;
import Employees.EmployeeComparator;
import Employees.StoreEmployee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Store {
    public static void main(String[] args) {

        List<StoreEmployee> storeEmployees = new ArrayList<>();

        storeEmployees.add(new StoreEmployee("Kaarel", 2019, 1007, "Rimi"));
        storeEmployees.add(new StoreEmployee("Pille", 2020, 1038, "Selver"));
        storeEmployees.add(new StoreEmployee("Kalle", 2018, 1019, "Maxima"));
        storeEmployees.add(new StoreEmployee("Kari", 2017, 1110, "Prisma"));
        storeEmployees.add(new StoreEmployee("Jenni", 2016, 1006, "Rimi"));
        storeEmployees.add(new StoreEmployee("Hanno", 2015, 1086, "Maxima"));

        for (StoreEmployee employee : storeEmployees) {
            System.out.println(employee);
        }

        var c0 = new EmployeeComparator<StoreEmployee>();
        var c1 = new Employee.EmployeeComparator<StoreEmployee>();
        var c2 = new StoreEmployee().new StoreComparator<>();

        sortIt(storeEmployees, c0);
        sortIt(storeEmployees, c1);
        sortIt(storeEmployees, c2);

        class NameSort<T extends Employee> implements Comparator<T> {
            @Override
            public int compare(T o1, T o2) {
                return o1.getName().compareTo(o2.getName());
            }
        }

        var c3 = new NameSort<StoreEmployee>();

        sortIt(storeEmployees, c3);

        var c4 = new Comparator<StoreEmployee>() {
            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };

        sortIt(storeEmployees, c4);

        sortIt(storeEmployees, new Comparator<StoreEmployee>() {
            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });

        sortIt(storeEmployees, (o1, o2) ->
                o1.getName().compareTo(o2.getName()));


    }

    public static <T> void sortIt(List<T> list, Comparator<? super T> comparator) {
        System.out.println("Sorting with a Comparator: " + comparator.toString());
        list.sort(comparator);
        for (T item : list) {
            System.out.println(item);
        }
        System.out.println();
    }
}
