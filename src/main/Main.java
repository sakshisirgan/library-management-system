package main;

import service.LibraryService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            LibraryService libraryService = new LibraryService();
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n=== Library Management System ===");
                System.out.println("1. Add Book");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. List Books");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter author: ");
                        String author = sc.nextLine();
                        libraryService.addBook(title, author);
                        break;
                    case 2:
                        System.out.print("Enter Book ID to issue: ");
                        int issueId = sc.nextInt();
                        libraryService.issueBook(issueId);
                        break;
                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        int returnId = sc.nextInt();
                        libraryService.returnBook(returnId);
                        break;
                    case 4:
                        libraryService.listBooks();
                        break;
                    case 5:
                        System.out.println("Thank You!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 5);

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
