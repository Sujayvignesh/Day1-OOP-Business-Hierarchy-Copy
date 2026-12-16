
package org.example;

public class Manager extends Employee {

    private double bonus;

    public Manager(String name, int employeeId, double basicSalary, double bonus) {
        super(name, employeeId, basicSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + bonus;
    }

    @Override
    public void displayDetails() {
        System.out.println("Role: Manager");
        super.displayDetails();
        System.out.println("Bonus: " + bonus);
    }
}
