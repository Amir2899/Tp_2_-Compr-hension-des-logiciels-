package school;

import school.model.*;
import school.service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== School Manager ===");
        EnrollmentService enrollmentService = new EnrollmentService();
        ReportService reportService = new ReportService(enrollmentService);

        Teacher t1 = new Teacher("Mr. Smith", "Math");
        Teacher t2 = new Teacher("Mrs. Johnson", "History");

        Course math = new Course("Mathematics", t1);
        Course history = new Course("History", t2);

        Student s1 = new Student("Alice", 18);
        Student s2 = new Student("Bob", 19);
        Student s3 = new Student("Charlie", 18);

        enrollmentService.enroll(s1, math);
        enrollmentService.enroll(s2, math);
        enrollmentService.enroll(s3, history);
        enrollmentService.enroll(s1, history);

        reportService.printCourseReport(math);
        reportService.printCourseReport(history);
    }
}
