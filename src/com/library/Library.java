package com.library;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Library {
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("A book with id " + book.getId() + " already exists.");
        }
        books.put(book.getId(), book);
    }

    public void removeBook(String bookId) {
        Book book = requireBook(bookId);
        if (book.isCheckedOut()) {
            throw new IllegalStateException("Cannot remove a book that is currently checked out.");
        }
        books.remove(bookId);
    }

    public void registerMember(Member member) {
        if (members.containsKey(member.getId())) {
            throw new IllegalArgumentException("A member with id " + member.getId() + " already exists.");
        }
        members.put(member.getId(), member);
    }

    public void removeMember(String memberId) {
        Member member = requireMember(memberId);
        if (!member.getBorrowedBookIds().isEmpty()) {
            throw new IllegalStateException("Cannot remove a member who still has borrowed books.");
        }
        members.remove(memberId);
    }

    public void checkOut(String bookId, String memberId) {
        Book book = requireBook(bookId);
        Member member = requireMember(memberId);
        if (book.isCheckedOut()) {
            throw new IllegalStateException("Book is already checked out.");
        }
        book.checkOut(memberId);
        member.borrow(bookId);
    }

    public void returnBook(String bookId) {
        Book book = requireBook(bookId);
        if (!book.isCheckedOut()) {
            throw new IllegalStateException("Book is not currently checked out.");
        }
        Member member = members.get(book.getBorrowerId());
        if (member != null) {
            member.giveBack(bookId);
        }
        book.returnBook();
    }

    public List<Book> listBooks() { return new ArrayList<>(books.values()); }
    public List<Member> listMembers() { return new ArrayList<>(members.values()); }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase(Locale.ROOT);
        List<Book> results = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase(Locale.ROOT).contains(q)
                    || b.getAuthor().toLowerCase(Locale.ROOT).contains(q)
                    || b.getId().toLowerCase(Locale.ROOT).contains(q)) {
                results.add(b);
            }
        }
        return results;
    }

    public Book requireBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) throw new IllegalArgumentException("No book with id " + bookId);
        return book;
    }

    public Member requireMember(String memberId) {
        Member member = members.get(memberId);
        if (member == null) throw new IllegalArgumentException("No member with id " + memberId);
        return member;
    }
}
