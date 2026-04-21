package com.library;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private boolean checkedOut;
    private String borrowerId;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.checkedOut = false;
        this.borrowerId = null;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isCheckedOut() { return checkedOut; }
    public String getBorrowerId() { return borrowerId; }

    public void checkOut(String borrowerId) {
        this.checkedOut = true;
        this.borrowerId = borrowerId;
    }

    public void returnBook() {
        this.checkedOut = false;
        this.borrowerId = null;
    }

    @Override
    public String toString() {
        String status = checkedOut ? "Checked out by " + borrowerId : "Available";
        return String.format("[%s] \"%s\" by %s - %s", id, title, author, status);
    }
}
