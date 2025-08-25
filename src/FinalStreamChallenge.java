import Engagement.Course;
import Engagement.CourseEngagement;
import Engagement.Student;


import java.time.LocalDate;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FinalStreamChallenge {

    public static void main(String[] args) {

        Course javaCourse = new Course("50", "Java Fundamentals");
        Course pythonCourse = new Course("45", "Python Basics");
        Course dataScience = new Course("42", "Data Science");


        Course[] availableCourses = {javaCourse, pythonCourse, dataScience};

        Supplier<Student> randomStudentSupplier = () -> {
            int numCourses = new Random().nextInt(3) + 1;

            List<Course> selectedCourses = new ArrayList<>();
            Random random = new Random();

            for (int i = 0; i < numCourses; i++) {
                Course course = availableCourses[random.nextInt(availableCourses.length)];
                if (!selectedCourses.contains(course)) {
                    selectedCourses.add(course);
                }
            }

            if (selectedCourses.isEmpty()) {
                selectedCourses.add(availableCourses[0]);
            }

            return Student.getRandomStudent(selectedCourses.toArray(new Course[0]));
        };

        List<Student> students = Stream.generate(randomStudentSupplier)
                .limit(10000)
                .filter(student -> student.getYearsSinceEnrolled() <= 4)
                .collect(Collectors.toList());

        while (students.size() < 10000) {
            Student newStudent = randomStudentSupplier.get();
            if (newStudent.getYearsSinceEnrolled() <= 4) {
                students.add(newStudent);
            }
        }
        System.out.println("Generated " + students.size() + " students from the past 4 years\n");

        System.out.println("QUESTION 1: Students enrolled in each course:");

        Map<String, Long> studentsPerCourse = students.stream()
                .flatMap(student -> student.getEngagementMap().keySet().stream())
                .collect(Collectors.groupingBy(
                        courseCode -> courseCode,
                        Collectors.counting()
                ));

        studentsPerCourse.forEach((course, count) ->
                System.out.println(course + ": " + count + " students"));

        System.out.println();

        System.out.println("QUESTION 2: Students by number of courses: ");

        Map<Integer, Long> studentsByCourseCount = students.stream()
                .collect(Collectors.groupingBy(
                        student -> student.getEngagementMap().size(),
                        Collectors.counting()
                ));

        studentsByCourseCount.forEach((courseCount, studentCount) ->
                System.out.println("Taking " + courseCount + " courses: " + studentCount + " students"));

        System.out.println();

        System.out.println("QUESTION 3: Average percentage complete for all courses: ");

        Map<String, Double> averageCompletionPerCourse = students.stream()
                .flatMap(student -> student.getEngagementMap().entrySet().stream()
                        .map(entry -> new AbstractMap.SimpleEntry<>(
                                entry.getKey(),
                                student.getPercentComplete(entry.getKey())
                        )))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.averagingDouble(Map.Entry::getValue)
                ));

        averageCompletionPerCourse.forEach((course, avgCompletion) ->
                System.out.println(course + ": " + String.format("%.2f", avgCompletion) + "% average completion"));

        Double overallAverage = students.stream()
                .flatMap(student -> student.getEngagementMap().keySet().stream()
                        .map(courseCode -> student.getPercentComplete(courseCode)))
                .collect(Collectors.averagingDouble(Double::doubleValue));

        System.out.println("Overall average completion: " + String.format("%.2f", overallAverage) + "%");
        System.out.println();

        System.out.println("QUESTION 4: Activity counts by year for each course: ");

        Map<String, Map<Integer, Long>> activityByYearByCourse = students.stream()
                .flatMap(student -> student.getEngagementMap().entrySet().stream()
                        .map(entry -> new AbstractMap.SimpleEntry<>(
                                entry.getKey(),
                                getLastActivityYear(entry.getValue())
                        )))
                .filter(entry -> entry.getValue() != null)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.groupingBy(
                                Map.Entry::getValue,
                                Collectors.counting()
                        )
                ));

        activityByYearByCourse.forEach((course, yearCounts) -> {
            System.out.println(course + ":");
            yearCounts.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry ->
                            System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " active students"));
            System.out.println();
        });

        System.out.println("ADDITIONAL:");

        String mostPopularCourse = studentsPerCourse.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");

        System.out.println("Most popular course: " + mostPopularCourse +
                " (" + studentsPerCourse.get(mostPopularCourse) + " students)");

        String highestCompletionCourse = averageCompletionPerCourse.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");

        System.out.println("Highest completion rate: " + highestCompletionCourse +
                " (" + String.format("%.2f", averageCompletionPerCourse.get(highestCompletionCourse)) + "%)");

        long studentsWithPerfectCompletion = students.stream()
                .filter(student -> student.getEngagementMap().keySet().stream()
                        .anyMatch(courseCode -> student.getPercentComplete(courseCode) == 100.0))
                .count();

        System.out.println("Students with 100% completion in at least one course: " + studentsWithPerfectCompletion);
    }

    private static Integer getLastActivityYear(CourseEngagement engagement) {
        Random random = new Random();
        int currentYear = LocalDate.now().getYear();
        return currentYear - random.nextInt(5);
    }
}