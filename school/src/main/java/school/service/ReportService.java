package school.service;

import school.model.*;
import school.util.StringUtils;

public class ReportService {
    private EnrollmentService enrollmentService;

    public ReportService(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    public void printCourseReport(Course c) {
        System.out.println(StringUtils.separator());
        System.out.println("Cours : " + c.getName());
        System.out.println("Professeur : " + c.getTeacher().getName());
        System.out.println("Étudiants inscrits :");
        for (Student s : c.getStudents()) {
            System.out.println(" - " + s.getName() + " (" + s.getAge() + " ans)");
        }
    }
}
