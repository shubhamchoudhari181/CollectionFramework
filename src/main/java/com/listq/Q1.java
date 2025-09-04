package com.listq;
import java.util.*;
public class Q1 {
	public static void main(String args[]) {
		ArrayList<Student> l=new ArrayList<Student>();
		Student s1=new Student("Shubham");
		Student s2=new Student("Shrikant");
		Student s3=new Student("Vrushabh");
		Student s4=new Student("Akash");
		Student s5=new Student("Vaibhav");
		l.add(s1);
		l.add(s2);
		l.add(s3);
		l.add(s4);
		l.add(s5);
		Iterator<Student> itr=l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
