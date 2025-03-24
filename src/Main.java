import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        int studentCount = 25;

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < studentCount; i++) {
            students.add(new Student());
        }

        students.add(new ScoredStudent());

//        printStudents(students);
//        printMoreStudents(students);

        ArrayList<ScoredStudent> scoredStudents = new ArrayList<>();
        for (int i = 0; i < studentCount; i++) {
            scoredStudents.add(new ScoredStudent());
        }

//        printStudents(scoredStudents);
//        printMoreStudents(scoredStudents);

        // testList(new ArrayList<String>(List.of("Apples", "Bananas", "Oranges")));
        // testList(new ArrayList<Integer>(List.of(1, 2, 3)));

//        var arrayList = new ArrayList<>(scoredStudents);

        ///var matches = arrayList.getMatches("Course", "Python");
        ///printMoreStudents(matches);

//        var students2021 = QueryList.getMatches(scoredStudents, "Python", "2021");
//        printMoreStudents(students2021);

        QueryList<ScoredStudent> queryList = new QueryList<>(scoredStudents);
        List<ScoredStudent> matches = queryList.getMatches("PercentComplete", "50");
        System.out.println("Students with percent <= 50%:");
        printMoreStudents(matches);

        System.out.println("Sorted by student Id:");
        Collections.sort(matches);
        printMoreStudents(matches);

        System.out.println("Sorted by percent:");
        matches.sort(Comparator.comparing(ScoredStudent::getPercentComplete));
        printMoreStudents(matches);

        System.out.println("Sorted by course:");
        matches.sort(Comparator.comparing(Student::getCourse, String.CASE_INSENSITIVE_ORDER));
        printMoreStudents(matches);
    }

    public static void testList(List<?> list) {
        for (var element : list) {
            if (element instanceof String s) {
                System.out.println("String: " + s.toUpperCase());
            } else if (element instanceof Integer i) {
                System.out.println("Integer: " + i.floatValue());
            }
        }
    }

    public static void printMoreStudents(List<? extends Student> students) {
        for (Student student : students) {
            System.out.println(student.getYearStarted() + ": " + student);
        }
        System.out.println();
    }

    public static <T extends Student> void printStudents(List<T> students) {
        for (T student : students) {
            System.out.println(student.getYearStarted() + ": " + student);
        }
        System.out.println();
    }

//    public static void printStudents(List<Student> students) {
//        for (Student student : students) {
//            System.out.println(student);
//        }
//        System.out.println();
//    }
}