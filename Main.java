package com.library;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        library.addBook(new Book(1, "Java Programming"));
        library.addBook(new Book(2, "Data Structures"));

        int choice;

        do {

            System.out.println("\n1 View Books");
            System.out.println("2 Issue Book");
            System.out.println("3 Return Book");
            System.out.println("4 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.showBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int issue = sc.nextInt();
                    library.issueBook(issue);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int ret = sc.nextInt();
                    library.returnBook(ret);
                    break;

                case 4:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

    }
}


