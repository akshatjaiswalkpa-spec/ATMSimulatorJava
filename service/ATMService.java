package service;

import model.Account;

public class ATMService {

    private final Account account;

    public ATMService(Account account) {
        this.account = account;
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + account.getBalance());
    }

    public void deposit(double amount) {
        account.deposit(amount);
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        account.withdraw(amount);
        System.out.println("Please collect your cash.");
    }
}
