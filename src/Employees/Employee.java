package Employees;

import java.util.Comparator;

public class Employee {
    public String name;
    public int yearStarted;
    public int employeeId;

    public Employee() {}

    public Employee(String name, int yearStarted, int employeeId) {
        this.name = name;
        this.yearStarted = yearStarted;
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return String.format("%d %-8s %d", employeeId, name, yearStarted);
    }

    public static class EmployeeComparator <T extends Employee>
            implements Comparator<Employee> {

        private final String sortType;

        public EmployeeComparator() {
            this.sortType = "name";
        }

        public EmployeeComparator(String sortType) {
            this.sortType = sortType;
        }

        @Override
        public int compare(Employee o1, Employee o2) {
            if (sortType.equalsIgnoreCase("yearStarted")) {
                return o1.yearStarted - o2.yearStarted;
            }
            return o1.name.compareTo(o2.name);
        }
    }
}
