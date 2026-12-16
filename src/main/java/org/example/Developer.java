
package org.example;

public class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String name, int employeeId, double basicSalary,
                     String programmingLanguage) {
        super(name, employeeId, basicSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + 5000;
    }

    @Override
    public void displayDetails() {
        System.out.println("Role: Developer");
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}
