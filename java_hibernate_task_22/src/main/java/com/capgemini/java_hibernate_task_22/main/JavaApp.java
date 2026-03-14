package com.capgemini.java_hibernate_task_22.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.capgemini.java_hibernate_task_22.entity.Member;
import com.capgemini.java_hibernate_task_22.entity.Workout;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class JavaApp {

	public static void execute() {

		Scanner sc = new Scanner(System.in);
		EntityManager em = HibernateUtil.getEntityManager();

		while (true) {

			System.out.println("\n===== MENU =====");
			System.out.println("1 Add Member with Workout");
			System.out.println("2 Search Member");
			System.out.println("3 Update Workout Duration");
			System.out.println("4 Delete Member");
			System.out.println("5 Exit");

			int choice = sc.nextInt();

			switch (choice) {

			// ADD MEMBER
			case 1:

				sc.nextLine();

				System.out.println("Enter name:");
				String name = sc.nextLine();

				System.out.println("Enter membership type:");
				String membership = sc.nextLine();

				System.out.println("Enter exercise name:");
				String exercise = sc.nextLine();

				System.out.println("Enter duration:");
				int duration = sc.nextInt();

				if (duration <= 0) {
					System.out.println("Duration must be positive");
					break;
				}

				sc.nextLine();

				System.out.println("Enter date yyyy-MM-dd:");
				String date = sc.nextLine();

				Member member = new Member(name, membership);
				Workout workout = new Workout(exercise, duration, LocalDate.parse(date));

				member.addWorkout(workout);

				EntityTransaction tx = em.getTransaction();
				tx.begin();
				em.persist(member);
				tx.commit();

				System.out.println("Member added successfully");

				break;

			// SEARCH MEMBER
			case 2:

				System.out.println("Enter member id:");
				int id = sc.nextInt();

				Member m = em.find(Member.class, id);

				if (m == null) {
					System.out.println("Member not found");
					break;
				}

				System.out.println("ID: " + m.getId());
				System.out.println("Name: " + m.getName());
				System.out.println("Membership: " + m.getMembershipType());

				System.out.println("Workouts:");

				for (Workout w : m.getWorkouts()) {

					System.out.println("  Exercise: " + w.getExerciseName());
					System.out.println("  Duration: " + w.getDuration());
					System.out.println("  Date: " + w.getWorkoutDate());
				}

				break;

			// UPDATE WORKOUT
			case 3:

				System.out.println("Enter memberId:");
				int mid = sc.nextInt();

				System.out.println("Enter workoutId:");
				int wid = sc.nextInt();

				System.out.println("Enter new duration:");
				int newDuration = sc.nextInt();

				if (newDuration <= 0) {
					System.out.println("Duration must be positive");
					break;
				}

				Member mem = em.find(Member.class, mid);

				if (mem == null) {
					System.out.println("Member not found");
					break;
				}

				boolean found = false;

				EntityTransaction tx2 = em.getTransaction();
				tx2.begin();

				for (Workout w : mem.getWorkouts()) {

					if (w.getId() == wid) {

						w.setDuration(newDuration);
						found = true;

						System.out.println("Workout updated successfully");
					}
				}

				tx2.commit();

				if (!found) {
					System.out.println("Workout not found");
				}

				break;

			// DELETE MEMBER
			case 4:

				System.out.println("Enter member id:");
				int did = sc.nextInt();

				Member del = em.find(Member.class, did);

				if (del == null) {
					System.out.println("Member not found");
					break;
				}

				EntityTransaction tx3 = em.getTransaction();

				tx3.begin();
				em.remove(del);
				tx3.commit();

				System.out.println("Member deleted successfully");

				break;

			case 5:
				System.out.println("Program Ended");
				System.exit(0);
			}
		}
	}
}