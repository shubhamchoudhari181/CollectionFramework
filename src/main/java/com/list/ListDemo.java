package com.list;
import java.util.*;
public class ListDemo {
	public static void main(String args[]) {
		Student s1=new Student("Shubham",2420);
		Student s2=new Student("Vrushabh",2419);
		Student s3=new Student("Akash",24202);
		Student s4=new Student("Shrikant",2490);
		Student s5=new Student("Chaitanya",2410);
		List<Student> l=new ArrayList<Student>();
		l.add(s1);
		l.add(s2);
		l.add(s3);
		l.add(s4);
		l.add(s5);
		l.sort((a,b)->
			a.getName().compareTo(b.getName()));
		
		System.out.println(l);
	}
}
