package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private int memberId;
    private String name;
    private List<Book> issuedBooks;
    private final int MAX_BOOKS = 3;
    
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }
    
    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Book> getIssuedBooks() { return issuedBooks; }
    
    public boolean canIssueBook() {
        return issuedBooks.size() < MAX_BOOKS;
    }
    
    public void addBook(Book book) {
        issuedBooks.add(book);
    }
    
    public void removeBook(Book book) {
        issuedBooks.remove(book);
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Books Issued: %d", 
                memberId, name, issuedBooks.size());
    }
}
