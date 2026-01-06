package Tax;

import java.util.Scanner;

public class DriverMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee Input
        System.out.println("Enter Employee ID:");
        int empId = sc.nextInt();

        sc.nextLine(); // consume newline
        System.out.println("Enter Employee Name:");
        String name = sc.nextLine();

        System.out.println("Enter Yearly Salary:");
        double salary = sc.nextDouble();

        Employee emp = new Employee(empId, name, salary);
        System.out.println("Income Tax: " + emp.calcTax());

        // Product Input
        System.out.println("\nEnter Product ID:");
        int pid = sc.nextInt();

        System.out.println("Enter Product Price:");
        double price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        int quantity = sc.nextInt();

        Product prod = new Product(pid, price, quantity);
        System.out.println("Sales Tax: " + prod.calcTax());

        sc.close();
    }
}

