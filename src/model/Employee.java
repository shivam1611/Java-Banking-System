package model;

public class Employee {
    String name;
    String designation;
    long salary;
    int age;
    public static int user_id = 401;
    final private int id;

    public Employee(String name, String designation, long salary, int age) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.age = age;
        this.id = user_id;
        user_id +=1;
    }
}
