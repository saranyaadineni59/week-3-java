package week3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManagementSystem {
    private final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nStudent Management System");
            System.out.println("1. Add student");
            System.out.println("2. List students");
            System.out.println("3. Find student by ID");
            System.out.println("4. Remove student by ID");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = readInt(scanner);
            switch (choice) {
                case 1 -> addStudent(scanner);
                case 2 -> listStudents();
                case 3 -> findStudent(scanner);
                case 4 -> removeStudent(scanner);
                case 5 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }

    private void addStudent(Scanner scanner) {
        System.out.print("Enter ID: ");
        int id = readInt(scanner);
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name required");
            return;
        }
        if (students.stream().anyMatch(s -> s.id == id)) {
            System.out.println("ID exists");
            return;
        }
        students.add(new Student(id, name));
        System.out.println("Added");
    }

    private void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void findStudent(Scanner scanner) {
        System.out.print("Enter ID: ");
        int id = readInt(scanner);
        Optional<Student> found = students.stream().filter(s -> s.id == id).findFirst();
        if (found.isPresent()) {
            System.out.println(found.get());
        } else {
            System.out.println("Not found");
        }
    }

    private void removeStudent(Scanner scanner) {
        System.out.print("Enter ID: ");
        int id = readInt(scanner);
        boolean removed = students.removeIf(s -> s.id == id);
        if (removed) {
            System.out.println("Removed");
        } else {
            System.out.println("Not found");
        }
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

    private static class Student {
        final int id;
        final String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Student{" + "id=" + id + ", name='" + name + "'}";
        }
    }
}

