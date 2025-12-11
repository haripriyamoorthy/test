//package com.in28minutes.oops;
//
//import java.util.Arrays;
//import java.util.stream.*;
//import java.util.*;
//
//class Employee {
//private int id;
//private String name;
//private double salary;
//
//// Constructor
//public Employee(int id, String name, double salary) {
//this.id = id;
//this.name = name;
//this.salary = salary;
//}
//
//// Getter
//public double getSalary() {
//return salary;
//}
//
//@Override
//public String toString() {
//return id + " - " + name + " - " + salary;
//}
//}
//
//public class maximum {
//public static void main(String[] args) {
//// Sample employees
//List<Employee> employees = Arrays.asList(
//new Employee(101, "Alice", 45000),
//new Employee(102, "Bob", 55000),
//new Employee(103, "Charlie", 70000),
//new Employee(104, "David", 60000),
//new Employee(105, "Eva", 70000) // duplicate max salary
//);
//
//// ✅ Option 1: Employee with max salary
//Optional<Employee> maxEmp = employees.stream()
//.max(Comparator.comparingDouble(Employee::getSalary));
//
//maxEmp.ifPresent(e ->
//System.out.println("Employee with Max Salary: " + e)
//);
//
//// ✅ Option 2: Only the max salary value
//double maxSalary = employees.stream()
//.mapToDouble(Employee::getSalary)
//.max()
//.orElse(0.0);
//
//System.out.println("Maximum Salary Value: " + maxSalary);
//}
//}
