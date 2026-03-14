package com.capgemini.java_jdbc_task_19.main;

import java.sql.*;
import java.util.Scanner;

public class JavaApp {

    public void execute() {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/gym_db";
        String user = "root";
        String password = "root";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            while (true) {

                System.out.println("\n===== MENU =====");
                System.out.println("1 Insert Member");
                System.out.println("2 Search Member");
                System.out.println("3 Update Fee");
                System.out.println("4 Delete Member");
                System.out.println("5 Exit");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.println("Enter Name:");
                        String name = sc.nextLine();

                        System.out.println("Enter Membership Type (Basic / Standard / Premium):");
                        String type = sc.nextLine();

                        System.out.println("Enter Fee:");
                        double fee = sc.nextDouble();

                        if (name.isEmpty() || fee <= 0 ||
                                !(type.equalsIgnoreCase("Basic") ||
                                type.equalsIgnoreCase("Standard") ||
                                type.equalsIgnoreCase("Premium"))) {

                            System.out.println("Invalid Input");
                            break;
                        }

                        String insert = "INSERT INTO member(name, membershipType, fee) VALUES (?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setString(1, name);
                        ps.setString(2, type);
                        ps.setDouble(3, fee);

                        ps.executeUpdate();

                        System.out.println("Member added successfully");

                        break;

                    case 2:

                        System.out.println("Enter ID:");
                        int id = sc.nextInt();

                        String search = "SELECT * FROM member WHERE id = ?";

                        PreparedStatement ps2 = con.prepareStatement(search);

                        ps2.setInt(1, id);

                        ResultSet rs = ps2.executeQuery();

                        if (rs.next()) {

                            System.out.println("ID: " + rs.getInt("id"));
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Membership Type: " + rs.getString("membershipType"));
                            System.out.println("Fee: " + rs.getDouble("fee"));

                        } else {

                            System.out.println("Member not found");
                        }

                        break;

                    case 3:

                        System.out.println("Enter ID:");
                        int uid = sc.nextInt();

                        System.out.println("Enter New Fee:");
                        double newFee = sc.nextDouble();

                        String update = "UPDATE member SET fee = ? WHERE id = ?";

                        PreparedStatement ps3 = con.prepareStatement(update);

                        ps3.setDouble(1, newFee);
                        ps3.setInt(2, uid);

                        int rows = ps3.executeUpdate();

                        if (rows > 0)
                            System.out.println("Membership fee updated successfully");
                        else
                            System.out.println("ID not found");

                        break;

                    case 4:

                        System.out.println("Enter ID:");
                        int did = sc.nextInt();

                        String delete = "DELETE FROM member WHERE id = ?";

                        PreparedStatement ps4 = con.prepareStatement(delete);

                        ps4.setInt(1, did);

                        int drows = ps4.executeUpdate();

                        if (drows > 0)
                            System.out.println("Member deleted successfully");
                        else
                            System.out.println("ID not found");

                        break;

                    case 5:

                        System.out.println("Exiting...");
                        System.exit(0);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

    }
}