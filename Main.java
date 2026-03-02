package ui;

import service.AccountService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountService service = new AccountService();

        while (true) {

            System.out.println("------ Online Banking System ------");
            System.out.println("1. Add Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    service.addAccount(name, balance);
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    int id1 = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount1 = sc.nextDouble();

                    service.deposit(id1, amount1);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int id2 = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount2 = sc.nextDouble();

                    service.withdraw(id2, amount2);
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int id3 = sc.nextInt();

                    service.checkBalance(id3);
                    break;

                case 5:
                    System.out.print("Enter Account ID: ");
                    int id4 = sc.nextInt();

                    service.deleteAccount(id4);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}