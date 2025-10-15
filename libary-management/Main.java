import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Libary library = new Libary();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Bibliotheksverwaltung ===");
            System.out.println("1. Buch hinzufügen");
            System.out.println("2. Bücher anzeigen");
            System.out.println("3. Buch ausleihen");
            System.out.println("4. Buch zurückgeben");
            System.out.println("0. Beenden");
            System.out.print("Auswahl: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Titel: ");
                    String title = scanner.nextLine();
                    System.out.print("Autor: ");
                    String author = scanner.nextLine();
                    library.addBook(title, author);
                }
                case 2 -> library.listBooks();
                case 3 -> {
                    library.listBooks();
                    System.out.print("Index des Buches: ");
                    int idx = scanner.nextInt() - 1;
                    library.borrowBook(idx);
                }
                case 4 -> {
                    library.listBooks();
                    System.out.print("Index des Buches: ");
                    int idx = scanner.nextInt() - 1;
                    library.returnBook(idx);
                }
                case 0 -> {
                    System.out.println("Programm beendet.");
                    return;
                }
                default -> System.out.println("Ungültige Eingabe.");
            }
        }
    }
}
