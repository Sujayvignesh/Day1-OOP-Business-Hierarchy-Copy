
package org.example;

public class Main {

    public static void main(String[] args) {

        Employee manager = new Manager(
                "Arun", 101, 50000, 10000
        );

        Employee developer = new Developer(
                "Rahul", 102, 40000, "Java"
        );

        Employee[] employees = {manager, developer};

        System.out.println("===== BUSINESS EMPLOYEE DETAILS =====");

        for (Employee employee : employees) {
            employee.displayDetails();
            System.out.println("Final Salary: " + employee.calculateSalary());
            System.out.println("--------------------------------");
        }
    }
}
