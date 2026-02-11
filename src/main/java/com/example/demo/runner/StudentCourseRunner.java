package com.example.demo.runner;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

@Component
public class StudentCourseRunner implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Clear existing data to avoid duplicates/errors on restart
        studentRepository.deleteAll();
        courseRepository.deleteAll();

        System.out.println("--- Seeding Database with Many-to-Many Data ---");

        // Create Courses
        Course c1 = new Course("Java Persistence API");
        Course c2 = new Course("Spring Framework Masterclass");
        Course c3 = new Course("Database Design Patterns");
        Course c4 = new Course("Web Security Basics");

        // Create Students
        Student s1 = new Student("James Gosling");
        Student s2 = new Student("Rod Johnson");
        Student s3 = new Student("Gavin King");

        // Enroll Students in Courses
        s1.addCourse(c1);
        s1.addCourse(c2);

        s2.addCourse(c2);
        s2.addCourse(c3);

        s3.addCourse(c1);
        s3.addCourse(c3);
        s3.addCourse(c4);

        // Save Students (which will cascade and save Courses due to
        // CascadeType.PERSIST/MERGE)
        studentRepository.saveAll(Arrays.asList(s1, s2, s3));

        System.out.println("--- Data Updated Successfully ---");

        // Final display
        System.out.println("--- Current Enrollments ---");
        studentRepository.findAll().forEach(student -> {
            System.out.print("Student: " + student.getName() + " -> Courses: ");
            student.getCourses().forEach(course -> System.out.print("[" + course.getCourseName() + "] "));
            System.out.println();
        });
    }
}
