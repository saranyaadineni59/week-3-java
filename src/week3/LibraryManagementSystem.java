package week3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class LibraryManagementSystem {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();

    public static void main(String[] args) {
        new LibraryManagementSystem().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add book");
            System.out.println("2. Register member");
            System.out.println("3. List books");
            System.out.println("4. List members");
            System.out.println("5. Borrow book");
            System.out.println("6. Return book");
            System.out.println("7. Search books by title");
            System.out.println("8. Exit");
            System.out.print("Choose: ");
            int choice = readInt(scanner);
            switch (choice) {
                case 1 -> addBook(scanner);
                case 2 -> registerMember(scanner);
                case 3 -> listBooks();
                case 4 -> listMembers();
                case 5 -> borrowBook(scanner);
                case 6 -> returnBook(scanner);
                case 7 -> searchBooks(scanner);
                case 8 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }

    private void addBook(Scanner scanner) {
        System.out.print("Enter book ID: ");
        int id = readInt(scanner);
        if (books.stream().anyMatch(b -> b.id == id)) {
            System.out.println("ID exists");
            return;
        }
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();
        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author required");
            return;
        }
        books.add(new Book(id, title, author));
        System.out.println("Added");
    }

    private void registerMember(Scanner scanner) {
        System.out.print("Enter member ID: ");
        int id = readInt(scanner);
        if (members.stream().anyMatch(m -> m.id == id)) {
            System.out.println("ID exists");
            return;
        }
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name required");
            return;
        }
        members.add(new Member(id, name));
        System.out.println("Registered");
    }

    private void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private void listMembers() {
        if (members.isEmpty()) {
            System.out.println("No members");
            return;
        }
        for (Member m : members) {
            System.out.println(m);
        }
    }

    private void borrowBook(Scanner scanner) {
        System.out.print("Enter book ID: ");
        int bookId = readInt(scanner);
        Optional<Book> bookOpt = books.stream().filter(b -> b.id == bookId).findFirst();
        if (bookOpt.isEmpty()) {
            System.out.println("Book not found");
            return;
        }
        Book book = bookOpt.get();
        if (book.borrowedBy != null) {
            System.out.println("Already borrowed");
            return;
        }
        System.out.print("Enter member ID: ");
        int memberId = readInt(scanner);
        Optional<Member> memberOpt = members.stream().filter(m -> m.id == memberId).findFirst();
        if (memberOpt.isEmpty()) {
            System.out.println("Member not found");
            return;
        }
        book.borrowedBy = memberId;
        System.out.println("Borrowed");
    }

    private void returnBook(Scanner scanner) {
        System.out.print("Enter book ID: ");
        int bookId = readInt(scanner);
        Optional<Book> bookOpt = books.stream().filter(b -> b.id == bookId).findFirst();
        if (bookOpt.isEmpty()) {
            System.out.println("Book not found");
            return;
        }
        Book book = bookOpt.get();
        if (book.borrowedBy == null) {
            System.out.println("Not borrowed");
            return;
        }
        book.borrowedBy = null;
        System.out.println("Returned");
    }

    private void searchBooks(Scanner scanner) {
        System.out.print("Enter title keyword: ");
        String kw = scanner.nextLine().trim().toLowerCase();
        boolean any = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(kw)) {
                System.out.println(b);
                any = true;
            }
        }
        if (!any) System.out.println("No matches");
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static class Book {
        final int id;
        final String title;
        final String author;
        Integer borrowedBy;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            String status = borrowedBy == null ? "available" : ("borrowed by " + borrowedBy);
            return "Book{" + "id=" + id + ", title='" + title + "', author='" + author + "', status=" + status + "}";
        }
    }

    private static class Member {
        final int id;
        final String name;

        Member(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Member{" + "id=" + id + ", name='" + name + "'}";
        }
    }
}

