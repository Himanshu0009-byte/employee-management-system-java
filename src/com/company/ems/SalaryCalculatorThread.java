package com.company.ems;

public class SalaryCalculatorThread extends Thread {
    private final Employee[] employees;

    public SalaryCalculatorThread(Employee[] employees) {
        super("SalaryCalculatorThread");
        this.employees = employees;
    }

    @Override
    public void run() {
        double totalPayroll = 0;
        for (Employee employee : employees) {
            totalPayroll += employee.calculateTotalSalary();
        }
        double average = employees.length > 0 ? totalPayroll / employees.length : 0;
        System.out.printf("[Worker] Average: %.1f%n", average);
    }
}
