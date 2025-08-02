package service;

import model.Account;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static model.Account.user_id;

public class AccountManager {
    private Account id;
    private Map<Integer, Account> accountMap = new HashMap<>();

    public void createAccount(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first name: ");
        String first_name = sc.next();
        System.out.println("Enter your last name: ");
        String last_name = sc.next();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Enter opening balance: ");
        double balance = sc.nextDouble();
        System.out.println("Set PIN:");
        String pin = sc.next();
        Account  acc = new Account(first_name, last_name,age, balance, pin);
        accountMap.put(acc.getId(), acc);
        System.out.println(accountMap);

    }

    public void viewAllAccounts(){
        for (Account acc: accountMap.values()){
            acc.displayInfo();
        }
    }

    public Account getAccountById(int id) {
        return accountMap.get(id);  // fast O(1) lookup
    }

    public static void main(String[] args) {
        AccountManager acc = new AccountManager();
                acc.createAccount();
                acc.createAccount();

                acc.viewAllAccounts();
    }
}
