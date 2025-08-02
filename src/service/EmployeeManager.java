package service;

import model.Account;
import model.Employee;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static model.Employee.emp_id;

public class EmployeeManager {
    private Employee id;
    private Map<Integer, Employee> employeMap = new HashMap<>();

    public void addEmployee() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        int age;
        while (true) {
            System.out.println("Enter your age:");
            String ageInput = sc.nextLine();
            try {
                age = Integer.parseInt(ageInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid age, please enter a number.");
            }
        }

        System.out.println("Enter your role:");
        String role = sc.nextLine();

        double salary;
        while (true) {
            System.out.println("Enter your salary:");
            String salaryInput = sc.nextLine();
            try {
                salary = Double.parseDouble(salaryInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid salary, please enter a decimal number.");
            }
        }

        System.out.println("Enter your phone number:");
        String phone = sc.nextLine();

        System.out.println("Enter your email address:");
        String email = sc.nextLine();

        Employee em = new Employee(name, role, salary, age, phone, email);
        employeMap.put(emp_id, em);
    }

    public void viewAllEmployees() {
        for (Employee acc : employeMap.values()) {
            acc.displayInfo();
        }
    }

    public static void main(String[] args) {
        EmployeeManager emObj = new EmployeeManager();
        emObj.addEmployee();
        emObj.addEmployee();
        emObj.viewAllEmployees();
    }

}
