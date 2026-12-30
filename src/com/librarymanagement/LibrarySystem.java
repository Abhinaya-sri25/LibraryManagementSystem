
package com.librarymanagement;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Register New Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.println("\n=== ADD NEW BOOK ===");

                        System.out.print("Enter ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Genre: ");
                        String genre = sc.nextLine();

                        Book book = new Book(
                                isbn, title, author, genre);

                        library.addBook(book);
                        break;

                    case 2:
                        System.out.println("\n=== REGISTER NEW MEMBER ===");

                        System.out.print("Enter Member ID: ");
                        String memberId = sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Contact: ");
                        String contact = sc.nextLine();

                        Member member = new Member(
                                memberId, name, contact);

                        library.addMember(member);
                        break;

                    case 3:
                        library.displayAllBooks();
                        break;

                    case 4:
                        library.displayAvailableBooks();
                        break;

                    case 5:
                        System.out.println("\n=== SEARCH BOOKS ===");

                        System.out.print("Enter search keyword: ");
                        String keyword = sc.nextLine();

                        ArrayList<Book> results =
                                library.searchBooks(keyword);

                        System.out.println("\nSearch Results:");

                        if (results.isEmpty()) {
                            System.out.println("No books found!");
                        } else {
                            for (Book b : results) {
                                b.displayInfo();
                            }
                        }
                        break;

                    case 6:
                        System.out.println("\n=== BORROW BOOK ===");

                        System.out.print("Enter Member ID: ");
                        String borrowMemberId = sc.nextLine();

                        System.out.print("Enter Book ISBN: ");
                        String borrowIsbn = sc.nextLine();

                        Member borrower =
                                library.findMemberById(borrowMemberId);

                        Book borrowBook =
                                library.findBookByIsbn(borrowIsbn);

                        if (borrower == null) {
                            System.out.println("Member not found!");
                        } else if (borrowBook == null) {
                            System.out.println("Book not found!");
                        } else if (borrower.borrowBook(borrowBook)) {

                            System.out.println("Book borrowed successfully!");
                            System.out.println("Member: "
                                    + borrower.getName());
                            System.out.println("Book: "
                                    + borrowBook.getTitle());
                            System.out.println("Due Date: "
                                    + LocalDate.now().plusDays(14));

                        } else {
                            System.out.println("Book is not available!");
                        }
                        break;

                    case 7:
                        System.out.println("\n=== RETURN BOOK ===");

                        System.out.print("Enter Member ID: ");
                        String returnMemberId = sc.nextLine();

                        System.out.print("Enter Book ISBN: ");
                        String returnIsbn = sc.nextLine();

                        Member returningMember =
                                library.findMemberById(returnMemberId);

                        Book returnBook =
                                library.findBookByIsbn(returnIsbn);

                        if (returningMember == null) {
                            System.out.println("Member not found!");
                        } else if (returnBook == null) {
                            System.out.println("Book not found!");
                        } else if (returningMember.returnBook(returnBook)) {
                            System.out.println("Book returned successfully!");
                        } else {
                            System.out.println(
                                    "This member has not borrowed this book!");
                        }
                        break;

                    case 8:
                        System.out.println(
                                "Thank you for using Library Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 8);

        sc.close();
    }
}
