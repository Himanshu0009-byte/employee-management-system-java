# Employee Management System in Java

A modular console-based Employee Management System based on the supplied Java project presentation.

## Features

- Packages and modular OOP structure
- `Person` base class and `Employee` subclass
- `Payable` interface
- Salary and bonus calculation
- Negative salary and bonus validation
- Invalid input handling with exceptions
- Dynamic employee array allocation
- Worker thread for average salary calculation
- Method overloading for salary display

## Project Structure

```text
src/
  com/company/ems/
    Payable.java
    Person.java
    Employee.java
    SalaryCalculatorThread.java
    EmployeeManagementSystem.java
```

## Run

```powershell
javac -d out src\com\company\ems\*.java
java -cp out com.company.ems.EmployeeManagementSystem
```

## Sample Input

```text
Enter number of employees: 3
Enter ID, name, salary, bonus: 101 Aman 75000 7000
Enter ID, name, salary, bonus: 102 Priya 88000 8000
Enter ID, name, salary, bonus: 103 Rahul 68000 6000
```
