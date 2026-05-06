package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import com.library.exception.BookNotFoundException;
import com.library.exception.MemberNotFoundException;
import com.library.exception.BookAlreadyIssuedException;
import java.util.*;

public class Library {
    private Map<Integer, Book> books;
    private Map<Integer, Member> members;
    
    public Library() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
    }
    
    // Add book - Polymorphism example via method overloading could be added
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
        System.out.println("Book added: " + book.getTitle());
    }
    
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member registered: " + member.getName());
    }
    
    // Issue book - Exception handling + OOPs
    public void issueBook(int bookId, int memberId) throws BookNotFoundException, 
            MemberNotFoundException, BookAlreadyIssuedException {
        
        Book book = books.get(bookId);
        if (book == null) throw new BookNotFoundException("Book ID " + bookId + " not found");
        if (book.isIssued()) throw new BookAlreadyIssuedException("Book already issued");
        
        Member member = members.get(memberId);
        if (member == null) throw new MemberNotFoundException("Member ID " + memberId + " not found");
        if (!member.canIssueBook()) throw new IllegalStateException("Member has reached max book limit");
        
        book.setIssued(true);
        member.addBook(book);
        System.out.println("Book '" + book.getTitle() + "' issued to " + member.getName());
    }
    
    public void returnBook(int bookId, int memberId) throws BookNotFoundException, MemberNotFoundException {
        Book book = books.get(bookId);
        Member member = members.get(memberId);
        
        if (book == null) throw new BookNotFoundException("Book not found");
        if (member == null) throw new MemberNotFoundException("Member not found");
        
        book.setIssued(false);
        member.removeBook(book);
        System.out.println("Book '" + book.getTitle() + "' returned by " + member.getName());
    }
    
    public void displayAllBooks() {
        System.out.println("\n=== All Books ===");
        books.values().forEach(System.out::println);
    }
    
    public void searchByAuthor(String author) {
        System.out.println("\n=== Books by " + author + " ===");
        books.values().stream()
             .filter(b -> b.getAuthor().equalsIgnoreCase(author))
             .forEach(System.out::println);
    }
}
