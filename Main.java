
package com.example.scheduler;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Scheduler scheduler = new Scheduler();

        while (true) {
            System.out.println("\n--- Task Scheduler ---");
            System.out.println("1. Add Task");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Enter task message: ");
                String message = sc.nextLine().trim();

                if (message.isEmpty()) {
                    System.out.println("Task message cannot be empty.");
                    continue;
                }

                System.out.print("Enter delay in seconds: ");

                try {
                    long delay = Long.parseLong(sc.nextLine().trim());

                    if (delay < 0) {
                        System.out.println(
                                "Delay cannot be negative.");
                        continue;
                    }

                    scheduler.schedule(
                            () -> System.out.println(
                                    "Task message: " + message),
                            delay);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Please enter a valid number.");
                }

            } else if (choice.equals("2")) {
                scheduler.shutdown();
                sc.close();
                System.out.println("Scheduler shutting down.");
                return;

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
