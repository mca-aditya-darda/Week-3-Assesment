package com.capgemini.java_jdbc_task_21.javaApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.capgemini.java_jdbc_task_21.main.DBConnection;

public class BookApp {

    public static void execute() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Book");
            System.out.println("2 Search Book");
            System.out.println("3 Update Price");
            System.out.println("4 Delete Book");
            System.out.println("5 Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    if (title.trim().isEmpty() || author.trim().isEmpty()) {
                        System.out.println("Title and Author cannot be empty");
                        break;
                    }

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    if (price <= 0) {
                        System.out.println("Price must be positive");
                        break;
                    }

                    String insertSQL = "INSERT INTO book(title, author, price) VALUES(?,?,?)";

                    try (Connection con = DBConnection.getConnection();
                         PreparedStatement ps = con.prepareStatement(insertSQL)) {

                        ps.setString(1, title);
                        ps.setString(2, author);
                        ps.setDouble(3, price);

                        int rows = ps.executeUpdate();

                        if (rows > 0)
                            System.out.println("Book added successfully");

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                case 2:

                    System.out.print("Enter id: ");
                    int id = sc.nextInt();

                    String searchSQL = "SELECT * FROM book WHERE id=?";

                    try (Connection con = DBConnection.getConnection();
                         PreparedStatement ps = con.prepareStatement(searchSQL)) {

                        ps.setInt(1, id);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (rs.next()) {

                                System.out.println("ID: " + rs.getInt("id"));
                                System.out.println("Title: " + rs.getString("title"));
                                System.out.println("Author: " + rs.getString("author"));
                                System.out.println("Price: " + rs.getDouble("price"));

                            } else {
                                System.out.println("Book not found");
                            }
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                case 3:

                    System.out.print("Enter id: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();

                    if (newPrice <= 0) {
                        System.out.println("Price must be positive");
                        break;
                    }

                    String updateSQL = "UPDATE book SET price=? WHERE id=?";

                    try (Connection con = DBConnection.getConnection();
                         PreparedStatement ps = con.prepareStatement(updateSQL)) {

                        ps.setDouble(1, newPrice);
                        ps.setInt(2, uid);

                        int rows = ps.executeUpdate();

                        if (rows > 0)
                            System.out.println("Book price updated successfully");
                        else
                            System.out.println("Book not found");

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                case 4:

                    System.out.print("Enter id: ");
                    int did = sc.nextInt();

                    String deleteSQL = "DELETE FROM book WHERE id=?";

                    try (Connection con = DBConnection.getConnection();
                         PreparedStatement ps = con.prepareStatement(deleteSQL)) {

                        ps.setInt(1, did);

                        int rows = ps.executeUpdate();

                        if (rows > 0)
                            System.out.println("Book deleted successfully");
                        else
                            System.out.println("Book not found");

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                case 5:

                    System.out.println("Program Ended");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}