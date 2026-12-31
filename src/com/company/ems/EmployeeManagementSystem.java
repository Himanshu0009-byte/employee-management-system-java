package com.company.ems;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees: ");
            int count = scanner.nextInt();
            if (count < 0) {
                throw new IllegalArgumentException("Employee count cannot be negative.");
            }

            Employee[] employees = new Employee[count];

            for (int i = 0; i < count; i++) {
                System.out.print("Enter ID, name, salary, bonus: ");
                int id = scanner.nextInt();
                String name = scanner.next();
                double salary = scanner.nextDouble();
                double bonus = scanner.nextDouble();

                if (salary < 0 || bonus < 0) {
                    System.out.println("[Validation] Negative values!");
                    return;
                }

                employees[i] = new Employee(id, name, salary, bonus);
            }

            double totalPayroll = 0;
            for (Employee employee : employees) {
                if (employee == null) {
                    continue;
                }
                employee.displayDetails();
                totalPayroll += employee.calculateTotalSalary();
            }

            SalaryCalculatorThread worker = new SalaryCalculatorThread(employees);
            worker.start();
            worker.join();

            double average = employees.length > 0 ? totalPayroll / employees.length : 0;
            if (count == 0) {
                System.out.println("[Info] No employees to calculate.");
            }
        } catch (InputMismatchException exception) {
            System.out.println("[Error] Enter valid numbers!");
        } catch (IllegalArgumentException exception) {
            System.out.println("[Error] " + exception.getMessage());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("[Error] Salary calculation interrupted.");
        } finally {
            scanner.close();
        }
    }
}
