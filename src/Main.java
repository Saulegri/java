import Employees.EmployeeComparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Saule", "Gri", LocalDate.of(2020, 5, 15)));
        employees.add(new Employee("Laura", "Bri", LocalDate.of(2019, 3, 22)));
        employees.add(new Employee("Karolina", "Kis", LocalDate.of(2021, 7, 10)));
        employees.add(new Employee("Tadas", "Mir", LocalDate.of(2010, 1, 12)));
        employees.add(new Employee("Laura", "Laku", LocalDate.of(2002, 9, 12)));



        processEmployees(employees);
    }

    public static void processEmployees(List<Employee> employees) {
        class EmployeeWrapper {
            private final Employee employee;
            private final String fullName;
            private final int yearsWorked;

            public EmployeeWrapper(Employee employee) {
                this.employee = employee;
                this.fullName = employee.firstName() + " " + employee.lastName();
                int currentYear = LocalDate.now().getYear();
                this.yearsWorked = currentYear - employee.hireDate().getYear();
            }

            public Employee getEmployee() {
                return employee;
            }

            public String getFullName() {
                return fullName;
            }

            public int getYearsWorked() {
                return yearsWorked;
            }

            @Override
            public String toString() {
                return  fullName + " has been an employee for " + yearsWorked + " years ";
            }
        }

        List<EmployeeWrapper> wrappers = new ArrayList<>();
        for (Employee employee : employees) {
            EmployeeWrapper wrapper = new EmployeeWrapper(employee);
            wrappers.add(wrapper);
        }

        Comparator<EmployeeWrapper> fullNameComparator = new Comparator<EmployeeWrapper>() {
            private final String sortType = "fullName";

            @Override
            public int compare(EmployeeWrapper w1, EmployeeWrapper w2) {
                if (sortType.equalsIgnoreCase("yearsWorked")) {
                    return Integer.compare(w1.getYearsWorked(), w2.getYearsWorked());
                }
                return w1.getFullName().compareTo(w2.getFullName());
            }
        };

        Comparator<EmployeeWrapper> yearsWorkedComparator = new Comparator<EmployeeWrapper>() {
            private final String sortType = "yearsWorked";

            @Override
            public int compare(EmployeeWrapper w1, EmployeeWrapper w2) {
                if (sortType.equalsIgnoreCase("yearsWorked")) {
                    return Integer.compare(w1.getYearsWorked(), w2.getYearsWorked());
                }
                return w1.getFullName().compareTo(w2.getFullName());
            }
        };

        System.out.println("Sorted by name:");
        wrappers.sort(fullNameComparator);
        for (EmployeeWrapper wrapper : wrappers) {
            System.out.println(wrapper);
        }

        System.out.println("\nSorted by years worked:");
        wrappers.sort(yearsWorkedComparator);
        for (EmployeeWrapper wrapper : wrappers) {
            System.out.println(wrapper);
        }
    }
}
