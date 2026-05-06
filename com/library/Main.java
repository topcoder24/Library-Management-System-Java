package com.library;

import com.library.model.Book;
import com.library.model.Member;
import com.library.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        
        // Adding books
        library.addBook(new Book(101, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(102, "Effective Java", "Joshua Bloch"));
        library.addBook(new Book(103, "Head First Java", "Kathy Sierra"));
        
        // Adding members
        library.addMember(new Member(1, "Amit Kumar"));
        library.addMember(new Member(2, "Rahul Sharma"));
        
        library.displayAllBooks();
        
        // Issue and return operations with exception handling
        try {
            library.issueBook(101, 1);
            library.issueBook(102, 1);
            library.returnBook(101, 1);
            library.searchByAuthor("Joshua Bloch");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        library.displayAllBooks();
    }
}
