package model;

public class Account {
    public static int user_id = 101;
    private int id ;
    private String first_name;
    private String last_name;
    private int age;
    private static long number = 1002004005;
    static String ifsc = "SBI004000";
    final private long account_number;
    private double balance;
    private String pin;


    public Account(String first_name, String last_name, int age, Double balance, String pin) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.age = age;
        this.account_number = number;
        this.balance = balance;
        this.id = user_id;
        this.pin = pin;
        number += 1;
        user_id+=1;
    }

    // ######################## MEthods inside account class #####################################

//    Deposit Methdod
    public void deposit(double amount) {
        this.balance += amount;
        System.out.println("Deposited Successfully! ✅");
    }

//    Withdraw Method
    public boolean withdraw(String pin, double amount) {
        if (!this.pin.equals(pin)) {
            System.out.println("Incorrect PIN, Try again ❌");
            return false;
        }
        if (amount > this.balance) {
            System.out.println("Insufficient Balance ❌");
            System.out.println(getBalance());
            return false;
        }
        this.balance -= amount;
        return true;
    }

//    return Check Balance method
    public Double getBalance() {
        return this.balance;
    }

    public void updateBalance(double value){
        this.balance = value;
    }

//    Display Information method
    public void  displayInfo(){
        System.out.println("Name: " + first_name + " " + last_name);
        System.out.println("Age: " + age);
        System.out.println("Account Number: " + account_number);
        System.out.println("IFSC: " + ifsc);
        System.out.println("Balance: " + balance);
        System.out.println("Account ID: "+ this.id);

    }
    public int getId(){
        return this.id;
    }

    public static void main(String[] args) {
        Account shivam = new Account("Shivam", "Sharma", 23, 200.20,"161102");
        System.out.println(shivam.account_number);
        Account radhika = new Account("Radhika", "Sharma", 23,500.40,"22323");
        System.out.println(radhika.account_number);
    }

}
