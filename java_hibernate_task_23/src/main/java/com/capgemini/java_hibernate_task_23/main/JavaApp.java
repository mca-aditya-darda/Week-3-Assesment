package com.capgemini.java_hibernate_task_23.main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import com.capgemini.java_hibernate_task_23.entity.Course;
import com.capgemini.java_hibernate_task_23.entity.Enrollment;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class JavaApp {

    public static void execute() {

        Scanner sc = new Scanner(System.in);
        EntityManager em = HibernateUtil.getEntityManager();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Course with Enrollment");
            System.out.println("2 Search Course");
            System.out.println("3 Update Enrollment Date");
            System.out.println("4 Delete Course");
            System.out.println("5 Exit");

            int choice = sc.nextInt();

            switch (choice) {

            // ADD COURSE
            case 1:

                sc.nextLine();

                System.out.println("Enter course name:");
                String cname = sc.nextLine();

                System.out.println("Enter instructor:");
                String instructor = sc.nextLine();

                System.out.println("Enter student name:");
                String student = sc.nextLine();

                System.out.println("Enter enrollment date yyyy-MM-dd:");
                String date = sc.nextLine();

                LocalDate enrollmentDate;

                try {
                    enrollmentDate = LocalDate.parse(date);
                } catch (DateTimeParseException ex) {
                    System.out.println("Invalid date format");
                    break;
                }

                Course course = new Course(cname, instructor);
                Enrollment e = new Enrollment(student, enrollmentDate);

                course.addEnrollment(e);

                EntityTransaction tx = em.getTransaction();

                tx.begin();
                em.persist(course);
                tx.commit();

                System.out.println("Course added successfully");

                break;

            // SEARCH COURSE
            case 2:

                System.out.println("Enter course id:");
                int id = sc.nextInt();

                Course c = em.find(Course.class, id);

                if (c == null) {
                    System.out.println("Course not found");
                    break;
                }

                System.out.println("ID: " + c.getId());
                System.out.println("Course: " + c.getCourseName());
                System.out.println("Instructor: " + c.getInstructor());

                System.out.println("Enrollments:");

                for (Enrollment en : c.getEnrollments()) {

                    System.out.println("  Student Name: " + en.getStudentName());
                    System.out.println("  Enrollment Date: " + en.getEnrollmentDate());
                }

                break;

            // UPDATE ENROLLMENT
            case 3:

                System.out.println("Enter courseId:");
                int cid = sc.nextInt();

                System.out.println("Enter enrollmentId:");
                int eid = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter new date yyyy-MM-dd:");
                String newDate = sc.nextLine();

                LocalDate updatedDate;

                try {
                    updatedDate = LocalDate.parse(newDate);
                } catch (DateTimeParseException ex) {
                    System.out.println("Invalid date format");
                    break;
                }

                Course co = em.find(Course.class, cid);

                if (co == null) {
                    System.out.println("Course not found");
                    break;
                }

                boolean found = false;

                EntityTransaction tx2 = em.getTransaction();
                tx2.begin();

                for (Enrollment en : co.getEnrollments()) {

                    if (en.getId() == eid) {

                        en.setEnrollmentDate(updatedDate);
                        found = true;

                        System.out.println("Enrollment updated successfully");
                    }
                }

                tx2.commit();

                if (!found) {
                    System.out.println("Enrollment not found");
                }

                break;

            // DELETE COURSE
            case 4:

                System.out.println("Enter course id:");
                int did = sc.nextInt();

                Course del = em.find(Course.class, did);

                if (del == null) {
                    System.out.println("Course not found");
                    break;
                }

                EntityTransaction tx3 = em.getTransaction();

                tx3.begin();
                em.remove(del);
                tx3.commit();

                System.out.println("Course deleted successfully");

                break;

            case 5:

                System.out.println("Program Ended");
                System.exit(0);
            }
        }
    }
}