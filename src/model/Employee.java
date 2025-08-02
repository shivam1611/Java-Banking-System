package model;

public class Employee {
    String name;
    String designation;
    Double salary;
    int age;
    String phone;
    String email;
    public static int emp_id = 401;
    final public int id;

    public Employee(String name, String designation, double salary, int age, String phone, String email) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.age = age;
        this.phone = phone;
        this.email = email;
        this.id = emp_id;
        emp_id +=1;
    }

    public void displayInfo() {
        System.out.println("EMPLOYEE NAME: " + this.name);
        System.out.println("EMPLOYEE ROLE: " + this.designation);
        System.out.println("EMPLOYEE SALARY: " + this.salary);
        System.out.println("EMPLOYEE AGE: " + this.age);
        System.out.println("EMPLOYEE PHONE: " + this.phone);
        System.out.println("EMPLOYEE EMAIL: " + this.email);
        System.out.println("EMPLOYEE ID: " + this.id);
    }
}
