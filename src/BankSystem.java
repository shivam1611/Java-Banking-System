import service.AccountManager;
import service.EmployeeManager;
import service.TransactionService;

import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {

        AccountManager accountManager = new AccountManager();
        EmployeeManager employeeManager = new EmployeeManager();
        TransactionService transactionService = new TransactionService(accountManager);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5.Fund Transfer");
            System.out.println("6. Add Employee");
            System.out.println("7. View Employees");
            System.out.println("8. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    accountManager.createAccount();
                    break;
                case 2:
                    accountManager.viewAllAccounts();
                    break;
                case 3: {
                    System.out.println("Enter the ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter the amount: ");
                    double amount = sc.nextDouble();
                    transactionService.deposit(id, amount);
                    break;
                }
                case 4:
                    System.out.println("Enter the ID: ");
                    int user_id = sc.nextInt();
                    System.out.println("Enter the amount: ");
                    double user_amount = sc.nextDouble();
                    transactionService.withdraw(user_id, user_amount);
                    break;
                case 5:
                    System.out.println("Enter the sender's Account ID: ");
                    int senderID = sc.nextInt();
                    System.out.println("Enter the amount:");
                    double amount = sc.nextDouble();
                    System.out.println("Enter the Reciever's account ID:");
                    int recieverID = sc.nextInt();
                    transactionService.transferAmount(senderID, amount,recieverID);
                    break;

                case 6:
                    employeeManager.addEmployee();
                    break;
                case 7:
                    employeeManager.viewAllEmployees();
                    break;
                case 0:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }


    }
}
