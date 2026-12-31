package com.company.ems;

public class Employee extends Person implements Payable {
    private final int id;
    private final double baseSalary;
    private final double bonus;

    public Employee(int id, String name, double baseSalary, double bonus) {
        super(name);
        this.id = id;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public int getId() {
        return id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    public void displayDetails() {
        System.out.println(id + ": \u20B9" + calculateTotalSalary());
    }

    public void displayDetails(String currencySymbol) {
        System.out.printf("%d: %s%.1f%n", id, currencySymbol, calculateTotalSalary());
    }
}
