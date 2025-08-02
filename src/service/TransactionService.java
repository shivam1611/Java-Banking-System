package service;

import model.Account;
import service.AccountManager;

import java.sql.SQLOutput;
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

    public Boolean transferAmount(int senderID, double amount, int recieverID) {
        Account senderAC = accountManager.getAccountById(senderID);
        Account recieverAC =accountManager.getAccountById(recieverID);
        if(senderAC == null){
            System.out.println("Sender's Account Not Found!!❌");
            return false;
        }
        if (recieverAC == null){
            System.out.println("Reciever's Account Not Found!!❌");
            return false;
        }

        if (senderAC.getBalance() > amount){
            senderAC.updateBalance(senderAC.getBalance() - amount);
            recieverAC.updateBalance(recieverAC.getBalance() + amount);
            System.out.println("Transaction Sucessfull ✅");
            System.out.println("Final Balance:" + senderAC.getBalance());
            return true;
        }
        else{
            System.out.println("Insufficient Balance❌");
            return false;
        }





    }
}
