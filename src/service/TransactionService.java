package service;

import model.Account;
import service.AccountManager;
import java.util.Scanner;

public class TransactionService {

    private AccountManager accountManager;

    public TransactionService(AccountManager accountManager) {
        this.accountManager = accountManager;
    }

    public void deposit(int id, double amount) {
        Account acc = accountManager.getAccountById(id);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found ❌");
        }
    }

    public void withdraw(int id, double amount) {
        Account acc = accountManager.getAccountById(id);
        if (acc != null) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your PIN: ");
            String pin = sc.nextLine();

            if (acc.withdraw(pin, amount)) {
                System.out.println("Withdrawn successfully ✅");
            } else {
                System.out.println("Withdrawal failed ❌");
            }
        } else {
            System.out.println("Account not found ❌");
        }
    }

    public void checkBalance(int id) {
        Account acc = accountManager.getAccountById(id);
        if (acc != null) {
            acc.getBalance();
        } else {
            System.out.println("Account not found ❌");
        }
    }
}
