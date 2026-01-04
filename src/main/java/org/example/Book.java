package org.example;

public class Book {
    int id;
    String name;
    String pdfPath;

    public Book(int id, String name, String pdfPath) {
        this.id = id;
        this.name = name;
        this.pdfPath = pdfPath;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + pdfPath;
    }
}
