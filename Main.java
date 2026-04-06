package com.plagiarism;

import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        PlagiarismService service = new PlagiarismService();

        while (true) {
            System.out.println("\n===== PLAGIARISM CHECKER =====");
            System.out.println("1. Compare Files");
            System.out.println("2. View History");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {

                try {
                    System.out.print("Enter first file path: ");
                    String path1 = sc.nextLine().replace("\"", "");

                    System.out.print("Enter second file path: ");
                    String path2 = sc.nextLine().replace("\"", "");

                    String text1 = service.readFile(path1);
                    String text2 = service.readFile(path2);

                    double percentage = service.calculateSimilarity(text1, text2);

                    System.out.println("\nPlagiarism Percentage: " + percentage + "%");

                    String level;
                    if (percentage <= 30) level = "LOW";
                    else if (percentage <= 70) level = "MEDIUM";
                    else level = "HIGH";

                    System.out.println("Plagiarism Level: " + level);

                    service.saveToDatabase(path1 + " vs " + path2, text1, percentage);

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (choice == 2) {

                try {
                    List<Document> docs = service.getAllDocuments();

                    System.out.println("\n--- HISTORY ---");

                    for (Document doc : docs) {
                        System.out.println(doc);
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

    }
}