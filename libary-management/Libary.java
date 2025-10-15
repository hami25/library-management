import java.util.*;
//import java.io.*;

public class Libary {
    private List<Book> books = new ArrayList<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("✔ Buch hinzugefügt: " + title);
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("Keine Bücher vorhanden.");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    public void borrowBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Ungültige Auswahl.");
            return;
        }
        Book book = books.get(index);
        if (book.isBorrowed()) {
            System.out.println("Buch ist bereits ausgeliehen.");
        } else {
            book.borrowBook();
            System.out.println("Buch ausgeliehen: " + book.getTitle());
        }
    }

    public void returnBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Ungültige Auswahl.");
            return;
        }
        Book book = books.get(index);
        if (!book.isBorrowed()) {
            System.out.println("Buch ist nicht ausgeliehen.");
        } else {
            book.returnBook();
            System.out.println("Buch zurückgegeben: " + book.getTitle());
        }
    }
}
