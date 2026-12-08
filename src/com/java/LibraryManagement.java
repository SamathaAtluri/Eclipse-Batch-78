
package com.java;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> books = new ArrayList<>();
        ArrayList<String> issuedBooks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- LIBRARY MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                System.out.println("Enter Book Name:");
                String book = sc.nextLine();

                books.add(book);

                System.out.println("Book Added Successfully");
                break;

            case 2:
                System.out.println("Available Books:");

                for (String b : books) {
                    if (!issuedBooks.contains(b)) {
                        System.out.println(b);
                    }
                }
                break;

            case 3:
                System.out.println("Enter Book Name:");
                String search = sc.nextLine();

                if (books.contains(search)) {
                    System.out.println("Book Found");
                } else {
                    System.out.println("Book Not Found");
                }
                break;

            case 4:
                System.out.println("Enter Book Name:");
                String issue = sc.nextLine();

                if (books.contains(issue) && !issuedBooks.contains(issue)) {
                    issuedBooks.add(issue);
                    System.out.println("Book Issued Successfully");
                } else {
                    System.out.println("Book Not Available");
                }
                break;

            case 5:
                System.out.println("Enter Book Name:");
                String returned = sc.nextLine();

                if (issuedBooks.contains(returned)) {
                    issuedBooks.remove(returned);
                    System.out.println("Book Returned Successfully");
                } else {
                    System.out.println("Book Not Issued");
                }
                break;

            case 6:
                System.out.println("Thank You!");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
