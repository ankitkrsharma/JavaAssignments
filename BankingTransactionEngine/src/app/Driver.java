package app;

import java.util.Scanner;
import exceptions.InvalidAmountException;
import exceptions.InsufficientBalanceException;
import repositories.AccountData;

public class Driver {

    static {
        System.out.println("Program starting......");
    }

    public static void main(String[] args) throws InvalidAmountException {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Savings Account");
            System.out.println("2. Add Current Account");
            System.out.println("3. View All Accounts");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Account No: ");
                    long accNo = sc.nextLong();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Balance: ");
                    long bal = sc.nextLong();

                    try {
                        AccountData.addAccount(accNo, name, bal);
                    } catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 2: {
                    System.out.print("Account No: ");
                    long accNo = sc.nextLong();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Balance: ");
                    long bal = sc.nextLong();
                    System.out.print("Overdraft Limit: ");
                    long limit = sc.nextLong();

                    try {
                        AccountData.addAccount(accNo, name, bal, limit);
                    } catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 3: {
                    if (AccountData.getAccounts().isEmpty()) {
                        System.out.println("No accounts available");
                    } else {
                        AccountData.getAccounts().forEach(System.out::println);
                    }
                    break;
                }

                case 4: {
                    System.out.print("Account Index: ");
                    int idx = sc.nextInt();
                    System.out.print("Amount: ");
                    long amt = sc.nextLong();

                    try {
                        AccountData.getAccounts().get(idx).deposit(amt);
                        System.out.println("Deposit successful");
                    } catch (IndexOutOfBoundsException | InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                }

                case 5: {
                    System.out.print("Account Index: ");
                    int idx = sc.nextInt();
                    System.out.print("Amount: ");
                    long amt = sc.nextLong();

                    try {
                        AccountData.getAccounts().get(idx).withdraw(amt);
                        System.out.println("Withdrawal successful");
                    } catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Invalid account index");
                    }
                    break;
                }

                case 6: {
                    System.out.println("Exiting...");
                    break;
                }

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
