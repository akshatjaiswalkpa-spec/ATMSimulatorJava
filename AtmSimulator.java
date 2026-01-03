import model.Account;
import service.ATMService;
import util.AccountStore;

import java.util.Scanner;

public class ATMSimulator {

    private static void showMenu() {
        System.out.println("\n--- ATM MENU ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        Account account = AccountStore.findAccountByPin(pin);

        if (account == null) {
            System.out.println("Authentication failed.");
            sc.close();
            return;
        }

        ATMService atmService = new ATMService(account);

        int choice;
        do {
            showMenu();
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        atmService.checkBalance();
                        break;
                    case 2:
                        System.out.print("Enter deposit amount: ");
                        atmService.deposit(sc.nextDouble());
                        break;
                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        atmService.withdraw(sc.nextDouble());
                        break;
                    case 4:
                        System.out.println("Session ended.");
                        break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 4);

        sc.close();
    }
}
