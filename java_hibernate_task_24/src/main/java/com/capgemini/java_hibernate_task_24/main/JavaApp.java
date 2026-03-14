package com.capgemini.java_hibernate_task_24.main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import com.capgemini.java_hibernate_task_24.entity.Dish;
import com.capgemini.java_hibernate_task_24.entity.Order;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class JavaApp {

    public static void execute() {

        Scanner sc = new Scanner(System.in);
        EntityManager em = HibernateUtil.getEntityManager();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Order with Dish");
            System.out.println("2 Search Order");
            System.out.println("3 Update Dish Quantity");
            System.out.println("4 Delete Order");
            System.out.println("5 Exit");

            int choice = sc.nextInt();

            switch (choice) {

            // ADD ORDER
            case 1:

                sc.nextLine();

                System.out.println("Enter customer name:");
                String cname = sc.nextLine();

                System.out.println("Enter order date yyyy-MM-dd:");
                String date = sc.nextLine();

                LocalDate orderDate;

                try {
                    orderDate = LocalDate.parse(date);
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format");
                    break;
                }

                System.out.println("Enter dish name:");
                String dish = sc.nextLine();

                System.out.println("Enter quantity:");
                int qty = sc.nextInt();

                if (qty <= 0) {
                    System.out.println("Quantity must be positive");
                    break;
                }

                System.out.println("Enter price:");
                double price = sc.nextDouble();

                if (price <= 0) {
                    System.out.println("Price must be positive");
                    break;
                }

                Order order = new Order(cname, orderDate);
                Dish d = new Dish(dish, qty, price);

                order.addDish(d);

                EntityTransaction tx = em.getTransaction();

                tx.begin();
                em.persist(order);
                tx.commit();

                System.out.println("Order added successfully");

                break;

            // SEARCH ORDER
            case 2:

                System.out.println("Enter order id:");
                int id = sc.nextInt();

                Order o = em.find(Order.class, id);

                if (o == null) {
                    System.out.println("Order not found");
                    break;
                }

                System.out.println("ID: " + o.getId());
                System.out.println("Customer: " + o.getCustomerName());
                System.out.println("Order Date: " + o.getOrderDate());

                System.out.println("Dishes:");

                for (Dish di : o.getDishes()) {

                    System.out.println("  Dish Name: " + di.getDishName());
                    System.out.println("  Quantity: " + di.getQuantity());
                    System.out.println("  Price: " + di.getPrice());
                }

                break;

            // UPDATE DISH
            case 3:

                System.out.println("Enter orderId:");
                int oid = sc.nextInt();

                System.out.println("Enter dishId:");
                int did = sc.nextInt();

                System.out.println("Enter new quantity:");
                int newQty = sc.nextInt();

                if (newQty <= 0) {
                    System.out.println("Quantity must be positive");
                    break;
                }

                Order ord = em.find(Order.class, oid);

                if (ord == null) {
                    System.out.println("Order not found");
                    break;
                }

                boolean found = false;

                EntityTransaction tx2 = em.getTransaction();
                tx2.begin();

                for (Dish di : ord.getDishes()) {

                    if (di.getId() == did) {

                        di.setQuantity(newQty);
                        found = true;

                        System.out.println("Dish updated successfully");
                    }
                }

                tx2.commit();

                if (!found) {
                    System.out.println("Dish not found");
                }

                break;

            // DELETE ORDER
            case 4:

                System.out.println("Enter order id:");
                int delid = sc.nextInt();

                Order del = em.find(Order.class, delid);

                if (del == null) {
                    System.out.println("Order not found");
                    break;
                }

                EntityTransaction tx3 = em.getTransaction();

                tx3.begin();
                em.remove(del);
                tx3.commit();

                System.out.println("Order deleted successfully");

                break;

            case 5:
                System.out.println("Program Ended");
                System.exit(0);
            }
        }
    }
}