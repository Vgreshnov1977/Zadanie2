package ru.greshnov.pro;

import java.util.ArrayList;

public class Employee {
    public Employee(String name, Integer age, String post) {
        this.name = name;
        this.age = age;
        this.post = post;
    }

    private String name;
    private Integer age;
    private String post;

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getPost() {
        return post;
    }

    public static ArrayList<Employee> lstImployee(){
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Иванов",40,"Инженер"));
        employees.add(new Employee("Петров",24,"Инженер"));
        employees.add(new Employee("Жуков",63,"Руководитель"));
        employees.add(new Employee("Кузнецов",37,"Конструктор"));
        employees.add(new Employee("Семенов",35,"Инженер"));
        employees.add(new Employee("Ухов",28,"Конструктор"));
        employees.add(new Employee("Ножкин",22,"Инженер"));
        employees.add(new Employee("Кац",54,"Испытатель"));
        employees.add(new Employee("Сомов",55,"Конструктор"));
        employees.add(new Employee("Купцов",48,"Инженер"));

        return employees;
    }
}
