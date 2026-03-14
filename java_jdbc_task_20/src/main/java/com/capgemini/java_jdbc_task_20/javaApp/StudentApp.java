package com.capgemini.java_jdbc_task_20.javaApp;

import java.sql.*;
import java.util.Scanner;

import com.capgemini.java_jdbc_task_20.main.DBConnection;

public class StudentApp {

    public static void execute() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Student");
            System.out.println("2 Search Student");
            System.out.println("3 Update Course");
            System.out.println("4 Delete Student");
            System.out.println("5 Exit");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                sc.nextLine();

                System.out.println("Enter name:");
                String name = sc.nextLine();

                System.out.println("Enter course:");
                String course = sc.nextLine();

                if(course.isEmpty()) {
                    System.out.println("Course cannot be empty");
                    break;
                }

                System.out.println("Enter semester:");
                int semester = sc.nextInt();

                try {

                    Connection con = DBConnection.getConnection();

                    String sql = "INSERT INTO student(name,course,semester) VALUES(?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, name);
                    ps.setString(2, course);
                    ps.setInt(3, semester);

                    ps.executeUpdate();

                    System.out.println("Student added successfully");

                } catch(Exception e) {
                    e.printStackTrace();
                }

                break;

            case 2:

                System.out.println("Enter id:");
                int id = sc.nextInt();

                try {

                    Connection con = DBConnection.getConnection();

                    String sql = "SELECT * FROM student WHERE id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if(rs.next()) {

                        System.out.println("ID: " + rs.getInt("id"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Course: " + rs.getString("course"));
                        System.out.println("Semester: " + rs.getInt("semester"));

                    }

                } catch(Exception e) {
                    e.printStackTrace();
                }

                break;

            case 3:

                System.out.println("Enter id:");
                int uid = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter new course:");
                String newCourse = sc.nextLine();

                try {

                    Connection con = DBConnection.getConnection();

                    String sql = "UPDATE student SET course = ? WHERE id = ?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, newCourse);
                    ps.setInt(2, uid);

                    ps.executeUpdate();

                    System.out.println("Course updated successfully");

                } catch(Exception e) {
                    e.printStackTrace();
                }

                break;

            case 4:

                System.out.println("Enter id:");
                int did = sc.nextInt();

                try {

                    Connection con = DBConnection.getConnection();

                    String sql = "DELETE FROM student WHERE id=?";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, did);

                    ps.executeUpdate();

                    System.out.println("Student deleted successfully");

                } catch(Exception e) {
                    e.printStackTrace();
                }

                break;

            case 5:

                System.out.println("Program Ended");
                System.exit(0);

            }

        }

    }
}