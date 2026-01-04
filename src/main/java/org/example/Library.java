package org.example;


import java.util.ArrayList;
import java.util.List;

public class Library {
    List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ PDF Book Added Successfully");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("❌ No books available");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public Book getBookById(int id) {
        for (Book b : books) {
            if (b.id == id) {
                return b;
            }
        }
        return null;
    }
}
