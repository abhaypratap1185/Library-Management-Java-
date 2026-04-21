package com.library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final Library library = new Library();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        app.seedSampleData();
        app.run();
    }

    private void seedSampleData() {
        library.addBook(new Book("B001", "The Pragmatic Programmer", "Andrew Hunt"));
        library.addBook(new Book("B002", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("B003", "Effective Java", "Joshua Bloch"));
        library.registerMember(new Member("M001", "Alice"));
        library.registerMember(new Member("M002", "Bob"));
    }

    private void run() {
        System.out.println("=== Library Management System ===");
        while (true) {
            printMenu();
            String choice = prompt("Choose an option: ").trim();
            try {
                switch (choice) {
                    case "1": addBook(); break;
                    case "2": removeBook(); break;
                    case "3": listBooks(); break;
                    case "4": searchBooks(); break;
                    case "5": registerMember(); break;
                    case "6": removeMember(); break;
                    case "7": listMembers(); break;
                    case "8": checkOutBook(); break;
                    case "9": returnBook(); break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("--------------------------------");
        System.out.println("1) Add book");
        System.out.println("2) Remove book");
        System.out.println("3) List books");
        System.out.println("4) Search books");
        System.out.println("5) Register member");
        System.out.println("6) Remove member");
        System.out.println("7) List members");
        System.out.println("8) Check out book");
        System.out.println("9) Return book");
        System.out.println("0) Exit");
        System.out.println("--------------------------------");
    }

    private String prompt(String message) {
        System.out.print(message);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return scanner.nextLine();
    }

    private void addBook() {
        String id = prompt("Book ID: ").trim();
        String title = prompt("Title: ").trim();
        String author = prompt("Author: ").trim();
        library.addBook(new Book(id, title, author));
        System.out.println("Book added.");
    }

    private void removeBook() {
        String id = prompt("Book ID to remove: ").trim();
        library.removeBook(id);
        System.out.println("Book removed.");
    }

    private void listBooks() {
        List<Book> books = library.listBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("Books:");
        for (Book b : books) System.out.println("  " + b);
    }

    private void searchBooks() {
        String query = prompt("Search query: ").trim();
        List<Book> results = library.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("No matching books.");
            return;
        }
        System.out.println("Results:");
        for (Book b : results) System.out.println("  " + b);
    }

    private void registerMember() {
        String id = prompt("Member ID: ").trim();
        String name = prompt("Name: ").trim();
        library.registerMember(new Member(id, name));
        System.out.println("Member registered.");
    }

    private void removeMember() {
        String id = prompt("Member ID to remove: ").trim();
        library.removeMember(id);
        System.out.println("Member removed.");
    }

    private void listMembers() {
        List<Member> members = library.listMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        System.out.println("Members:");
        for (Member m : members) System.out.println("  " + m);
    }

    private void checkOutBook() {
        String bookId = prompt("Book ID: ").trim();
        String memberId = prompt("Member ID: ").trim();
        library.checkOut(bookId, memberId);
        System.out.println("Checked out.");
    }

    private void returnBook() {
        String bookId = prompt("Book ID to return: ").trim();
        library.returnBook(bookId);
        System.out.println("Returned.");
    }
}
