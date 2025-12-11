package com.in28minutes.oops;

import java.util.*;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Override equals() and hashCode() for correct Set behavior
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "[" + id + ", '" + name + "']";
    }
}

public class FindDuplicates {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "haripriya"),
            new Employee(102, "kumar"),
            new Employee(101, "haripriya")
        );
     
        Set<Employee> seen = new HashSet<>();
        Set<Employee> duplicates = new HashSet<>();

        for (Employee emp : employees) {
            if (!seen.add(emp)) {
                duplicates.add(emp);
            }
        }

        System.out.println("Duplicate Employees:");
        for (Employee emp : duplicates) {
            System.out.println(emp);
        }
    }
}
