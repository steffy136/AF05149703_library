package com.library;

import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter title: ");
            String title = sc.nextLine();

            System.out.print("Enter author: ");
            String author = sc.nextLine();

            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            Book book = new Book(title, author, price, quantity);
            dao.addBook(book);

        } else if (choice == 2) {
            dao.viewBooks();

        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}