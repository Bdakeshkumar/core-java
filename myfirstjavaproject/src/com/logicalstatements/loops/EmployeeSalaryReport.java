package com.logicalstatements.loops;

import java.util.Scanner;
//case study
public class EmployeeSalaryReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== EMPLOYEE SALARY REPORT =====");

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of employees must be greater than 0.");
            return;
        }

        double highest = 0;
        double lowest = 0;
        double total = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter salary of employee " + i + ": ");
            double salary = sc.nextDouble();

            // First salary
            if (i == 1) {
                highest = salary;
                lowest = salary;
            }

            // Find highest salary
            if (salary > highest) {
                highest = salary;
            }

            // Find lowest salary
            if (salary < lowest) {
                lowest = salary;
            }

            // Calculate total
            total = total + salary;
        }

        double average = total / n;

        System.out.println("\n===== SALARY REPORT =====");
        System.out.println("Highest Salary : " + highest);
        System.out.println("Lowest Salary  : " + lowest);
        System.out.println("Total Salary   : " + total);
        System.out.println("Average Salary : " + average);

        sc.close();
    }
}