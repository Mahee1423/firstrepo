package com.java8;

import java.util.function.*;

class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class FuncInt {

    public static void main(String[] args) {

        // Supplier
        Supplier<Employee> supplier = () -> 
        new Employee(101, "Sai Kumari", 85000);

        Employee emp = supplier.get();

        // Predicate
        Predicate<Employee> highSalary =
                e -> e.getSalary() >= 50000;

        // Function
        Function<Employee, String> designation =
                e -> {
                    if (e.getSalary() >= 100000)
                        return "Manager";
                    else if (e.getSalary() >= 70000)
                        return "Senior Developer";
                    else if (e.getSalary() >= 40000)
                        return "Developer";
                    else
                        return "Trainee";
                };

        // Consumer
        Consumer<Employee> display =
                e -> {
                    System.out.println("ID          : " + e.getId());
                    System.out.println("Name        : " + e.getName());
                    System.out.println("Salary      : " + e.getSalary());
                    System.out.println("Designation : "
                            + designation.apply(e));

                    System.out.println("High Salary : "
                            + highSalary.test(e));
                };

        display.accept(emp);
    }
}