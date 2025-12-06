package week3;

import java.util.Scanner;

public class BankingApp {
    private Account account;

    public static void main(String[] args) {
        new BankingApp().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String number = scanner.nextLine().trim();
        System.out.print("Enter initial balance: ");
        double initial = readDouble(scanner);
        account = new Account(number, initial);
        boolean running = true;
        while (running) {
            System.out.println("\nBanking App");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = readInt(scanner);
            switch (choice) {
                case 1 -> deposit(scanner);
                case 2 -> withdraw(scanner);
                case 3 -> System.out.println("Balance: " + account.getBalance());
                case 4 -> running = false;
                default -> System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }

    private void deposit(Scanner scanner) {
        System.out.print("Amount: ");
        double amount = readDouble(scanner);
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        account.deposit(amount);
        System.out.println("Deposited");
    }

    private void withdraw(Scanner scanner) {
        System.out.print("Amount: ");
        double amount = readDouble(scanner);
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        boolean ok = account.withdraw(amount);
        if (ok) {
            System.out.println("Withdrawn");
        } else {
            System.out.println("Insufficient funds");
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

    private static double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static class Account {
        private final String number;
        private double balance;

        Account(String number, double balance) {
            this.number = number;
            this.balance = balance;
        }

        double getBalance() {
            return balance;
        }

        void deposit(double amount) {
            balance += amount;
        }

        boolean withdraw(double amount) {
            if (amount > balance) return false;
            balance -= amount;
            return true;
        }
    }
}

