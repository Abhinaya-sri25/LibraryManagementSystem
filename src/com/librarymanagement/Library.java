
package com.librarymanagement;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Add member
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member registered successfully!");
    }

    // Find book using ISBN
    public Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    // Find member using ID
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    // Search books
    public ArrayList<Book> searchBooks(String keyword) {

        ArrayList<Book> results = new ArrayList<>();
        keyword = keyword.toLowerCase();

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)
                    || book.getGenre().toLowerCase().contains(keyword)) {

                results.add(book);
            }
        }

        return results;
    }

    // Display all books
    public void displayAllBooks() {

        System.out.println("\n=== ALL BOOKS ===");

        if (books.isEmpty()) {
            System.out.println("No books in library!");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
        }
    }

    // Display available books
    public void displayAvailableBooks() {

        System.out.println("\n=== AVAILABLE BOOKS ===");

        boolean found = false;

        for (Book book : books) {

            if (book.isAvailable()) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books available at the moment!");
        }
    }
}
