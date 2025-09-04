package com.demo;

import java.util.*;

public class Demo1 {
	public static void main(String args[]) {
		Employee e1 = new Employee("Ramesh JAdhav", "CC", 10000);
		Employee e2 = new Employee("Milind Godase", "Python", 54000);
		Employee e3 = new Employee("Rupal Taware", "DSA", 10000);
		Employee e4 = new Employee("Surekha Balme", "Java", 1000);
		Employee e5 = new Employee("Dushyant Bodake", "CC", 1000);
//		TreeSet<Employee> t=new TreeSet<Employee>(new myComparator());
//		t.add(e1);
//		t.add(e2);
//		t.add(e3);
//		t.add(e4);
//		t.add(e5);
//		System.out.println(t);
		TreeSet<Employee> t1 = new TreeSet<Employee>(Comparator
				.comparing(Employee::getDepartment).thenComparing(Employee::getSalary)
				.thenComparing(Employee::getName).reversed());
		t1.add(e1);
		t1.add(e2);
		t1.add(e3);
		t1.add(e4);
		t1.add(e5);
		System.out.println(t1);
		t1.forEach(System.out::println);
	}
}
