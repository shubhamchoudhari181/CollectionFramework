	package com.collection.set;
	import java.util.*;
	class Elective {
		private String e_name;
		private int e_id;
		private Teacher te;
		public Elective(String name, int id,Teacher te) {
			super();
			this.e_name = name;
			this.e_id = id;
			this.te=te;
		}
		public String getE_name() {
			return e_name;
		}
		public void setE_name(String e_name) {
			this.e_name = e_name;
		}
		public int getE_id() {
			return e_id;
		}
		public void setE_id(int e_id) {
			this.e_id = e_id;
		}
		public Teacher getTe() {
			return te;
		}
		public void setTe(Teacher te) {
			this.te = te;
		}
		@Override
		public String toString() {
			return "Elective [e_name=" + e_name + ", e_id=" + e_id + ", te=" + te + "]";
		}
		
		
	}
		
	
	class Student implements Comparable<Student>{
		private String name;
		private int roll;
		private Elective ele;
		
		
		
		public Student(String name, int roll, Elective ele) {
			super();
			this.name = name;
			this.roll = roll;
			this.ele = ele;
			
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getRoll() {
			return roll;
		}
		public void setRoll(int roll) {
			this.roll = roll;
		}
		
		public Elective getEle() {
			return ele;
		}
		public void setEle(Elective ele) {
			this.ele = ele;
		}
	//	
	//	public Teacher getTe() {
	//		return te;
	//	}
	//	public void setTe(Teacher te) {
	//		this.te = te;
	//	}
		
		@Override
		public String toString() {
			return "Student [name=" + name + ", roll=" + roll + ", ele=" + ele  +  "]\n";
		}
		public int compareTo(Student s)
		{
			Elective  s1=this.getEle();
			Elective s2=s.getEle();
	//	?
			Teacher t1=s1.getTe();
			Teacher t2=s2.getTe();
			
			Integer so1=t1.getT_id();
			Integer so2=t2.getT_id();
	;		
			
		
	//		String n2=s.getName();
	//		
	//		if(so1.compareTo(so2)==0) {
	//			return n1.compareTo(n2);
	//		}
	//		else {
	//			return so1.compareTo(so2);
	//		}
			return so1.compareTo(so2);
		}
			
		
	}
	
	public class Ex1 {
	public static void main(String args[]) {
		Teacher godase=new Teacher("Millind Godase",199);
		Teacher Jadhav=new Teacher("Ramesh Jadhav",150);
		Teacher Bhinge=new Teacher("Monalisa Bhinge",200);
		Elective cloud=new Elective("Cloud Computing",123,godase);
		Elective mern=new Elective("MERN Stack",90,Bhinge);
		Elective cyber=new Elective("Cyber Security",100,Jadhav);
		Student s1=new Student("Shubham0",99,cloud);
		Student s2=new Student ("Shrikant",97,mern);
		Student s3=new Student("Gaurav",100,cloud);
		Student s4=new Student("Chaitanya",10,cyber);
		Student s5=new Student("Vikas",110,cyber);
		TreeSet <Student> t=new TreeSet<Student>();
		t.add(s1);
		t.add(s2);
		t.add(s3);
		t.add(s4);
		t.add(s5);
		System.out.println(t);
		}
	}
