package com.library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String id;
    private final String name;
    private final List<String> borrowedBookIds;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBookIds = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedBookIds() { return borrowedBookIds; }

    public void borrow(String bookId) { borrowedBookIds.add(bookId); }
    public void giveBack(String bookId) { borrowedBookIds.remove(bookId); }

    @Override
    public String toString() {
        return String.format("[%s] %s (borrowed: %d)", id, name, borrowedBookIds.size());
    }
}
