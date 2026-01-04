package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n📚 PDF Library Management System");
            System.out.println("1. Add PDF Book");
            System.out.println("2. View Books");
            System.out.println("3. Open & Analyze PDF");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter PDF Path: ");
                    String path = sc.nextLine();

                    library.addBook(new Book(id, name, path));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();

                    Book book = library.getBookById(bid);
                    if (book == null) {
                        System.out.println("❌ Book not found");
                        break;
                    }

                    // Read PDF ONCE
                    String text = PDFManager.readPDF(book.pdfPath);

                    System.out.println("\n📖 PDF OPENED SUCCESSFULLY");
                    System.out.println("--------------------------------------------------");
                    System.out.println(text);   // 🔥 FULL TEXT SHOW
                    System.out.println("--------------------------------------------------");

                    // 🔁 PDF OPERATIONS LOOP
                    while (true) {
                        System.out.println("\n📘 PDF Operations");
                        System.out.println("1. Word Count");
                        System.out.println("2. Search Text");
                        System.out.println("3. Replace Text");
                        System.out.println("4. Show PDF Text Again");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Choose option: ");

                        int op = sc.nextInt();
                        sc.nextLine();

                        if (op == 1) {
                            System.out.println("📊 Total Words: " + PDFManager.wordCount(text));
                        }
                        else if (op == 2) {
                            System.out.print("Enter keyword: ");
                            String key = sc.nextLine();
                            System.out.println(
                                    PDFManager.searchText(text, key)
                                            ? "✅ Keyword Found"
                                            : "❌ Keyword Not Found"
                            );
                        }
                        else if (op == 3) {
                            System.out.print("Old Word: ");
                            String oldW = sc.nextLine();
                            System.out.print("New Word: ");
                            String newW = sc.nextLine();

                            text = PDFManager.replaceText(text, oldW, newW);
                            System.out.println("✅ Text replaced successfully");

                            System.out.print("Save modified PDF? (yes/no): ");
                            String ans = sc.nextLine();

                            if (ans.equalsIgnoreCase("yes")) {
                                System.out.print("Enter output PDF path: ");
                                String out = sc.nextLine();
                                PDFManager.saveTextAsPDF(text, out);
                                System.out.println("💾 Modified PDF saved successfully");
                            }
                        }
                        else if (op == 4) {
                            System.out.println("\n📄 PDF TEXT");
                            System.out.println("--------------------------------------------------");
                            System.out.println(text);
                            System.out.println("--------------------------------------------------");
                        }
                        else if (op == 5) {
                            System.out.println("↩ Back to Main Menu");
                            break;   // 🔥 Exit PDF loop only
                        }
                        else {
                            System.out.println("❌ Invalid option");
                        }
                    }
                    break;

                case 4:
                    System.out.println("👋 Exiting...");
                    return;

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}