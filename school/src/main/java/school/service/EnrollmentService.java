package school.service;

import school.model.*;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Course> courses = new ArrayList<>();

    public void enroll(Student s, Course c) {
        c.addStudent(s);
        s.addCourse(c);
        if (!courses.contains(c)) {
            courses.add(c);
        }
        System.out.println(s.getName() + " inscrit à " + c.getName());
    }

    public List<Course> getCourses() {
        return courses;
    }
}
