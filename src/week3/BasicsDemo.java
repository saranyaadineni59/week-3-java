package week3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BasicsDemo {
    public static void main(String[] args) {
        System.out.println("Java Basics Demo");

        int x = 10;
        double y = 3.14;
        char c = 'A';
        boolean flag = true;
        String s = "Hello";

        if (x > 5) {
            System.out.println("x > 5");
        } else {
            System.out.println("x <= 5");
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("for: " + i);
        }

        int w = 0;
        while (w < 3) {
            System.out.println("while: " + w);
            w++;
        }

        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int n : arr) {
            sum += n;
        }
        System.out.println("array sum: " + sum);

        List<String> list = new ArrayList<>();
        list.add("alpha");
        list.add("beta");
        list.add("gamma");
        for (String item : list) {
            System.out.println("list item: " + item);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = readInt(scanner);
        System.out.println("Input: " + name + ", " + age);
        scanner.close();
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
}

