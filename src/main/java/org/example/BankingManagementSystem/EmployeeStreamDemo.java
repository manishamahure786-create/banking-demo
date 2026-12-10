package org.example.BankingManagementSystem;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Arrays;

public class EmployeeStreamDemo {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(  //stores seven Employee objects in a List.
                //employees is the List variable
                new Employee(101, "John", "IT", 60000),
                new Employee(102, "David", "HR", 40000),
                new Employee(103, "Smith", "IT", 80000),
                new Employee(104, "Mary", "Finance", 50000),
                new Employee(105, "Peter", "HR", 45000),
                new Employee(106, "Alex", "IT", 90000),
                new Employee(107, "Sara", "Finance", 70000)
        );


//1. Display all Employees

System.out.println("All Employees:");
employees.forEach(System.out::println);

//2.Find employees whose salary is greater than 50,000
//


    }
}