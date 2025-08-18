import Engagement.Course;
import Engagement.Student;


import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperationsExample {

    public static void main(String[] args) {

        Course jac = new Course("jac", "100");
        Course pbc = new Course("pbc", "50");
        Course gamesCourse = new Course("Creating Games in Java", "75");


        List<Student> students = Stream.generate(() -> Student.getRandomStudent(jac, pbc))
                .limit(5000)
                .toList();

        System.out.println("Generated " + students.size() + " students");

        Optional<Object> avgUsingReduce = students.stream()
                .map(student -> student.getPercentComplete("jac"))
                .reduce(Double::sum)
                .map(sum -> sum / students.size());

        double averagePercentage = (double) avgUsingReduce.orElse(0.0);
        System.out.println("Average percentage completed for JAC course: " + averagePercentage + "%");

        double threshold = averagePercentage * 1.25;

        List<Student> highPerformers = students.stream()
                .filter(student -> student.getPercentComplete("jac") > threshold)
                .collect(Collectors.toList());

        System.out.println("Students with more than " + threshold + "% completion: " +
                highPerformers.size());


        List<Student> topTenLongestEnrolled = students.stream()
                .filter(student -> student.getMonthsSinceActive("jac") < 12)
                .sorted(Comparator.comparing((Student s) -> s.getYearEnrolled())
                        .thenComparing(s -> s.getMonthsSinceActive("jac")))
                .limit(10)
                .collect(Collectors.toList());

        System.out.println("Top 10 longest enrolled active students selected for trial");

        topTenLongestEnrolled.forEach(student -> student.addCourse(gamesCourse));

        System.out.println("Added 'Creating Games in Java' course to " +
                topTenLongestEnrolled.size() + " students");

        System.out.println("\nSample of students selected for the new course:");
        topTenLongestEnrolled.stream()
                .limit(5)
                .forEach(student ->
                        System.out.println("Student ID: " + student.getStudentId() +
                                ", Year Enrolled: " + student.getYearEnrolled() +
                                ", JAC Progress: " + String.format("%.2f", student.getPercentComplete("jac")) + "%"));

        long studentsWithGamesCourse = topTenLongestEnrolled.stream()
                .filter(student -> student.getEngagementMap().containsKey("Creating Games in Java"))
                .count();

        System.out.println("\nVerification: " + studentsWithGamesCourse +
                " students now have the 'Creating Games in Java' course");

        System.out.println("\nAdditional Statistics:");
        System.out.println("Average age of selected students: " +
                topTenLongestEnrolled.stream()
                        .mapToInt(Student::getAge)
                        .average()
                        .orElse(0.0));

        System.out.println("Countries represented: " +
                topTenLongestEnrolled.stream()
                        .map(Student::getCountryCode)
                        .distinct()
                        .collect(Collectors.joining(", ")));
    }
}