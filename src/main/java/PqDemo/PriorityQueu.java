package PqDemo;
import java.util.*;
public class PriorityQueu {
	public static void main(String args[]) {
		Employee e1=new Employee("Shubham",23);
		Employee e2=new Employee("Vrushabh",20);
		Employee e3=new Employee("Deepak",40);
		Employee e4=new Employee("Akash",2);
		Employee e5=new Employee("Chaitanay",50);
		PriorityQueue<Employee> p=new PriorityQueue<Employee>();
		p.offer(e1);
		p.offer(e2);
		p.offer(e3);
		p.offer(e4);
		p.offer(e5);
		p.offer(e1);
		System.out.println(p);
//		PriorityQueue<Employee> p1=new PriorityQueue<Employee>(10,new MyComparator());
//		p1.offer(e1);
//		p1.offer(e2);
//		p1.offer(e3);
//		p1.offer(e4);
//		p1.offer(e5);
//		while (!p1.isEmpty()) {
//		    System.out.println(p1.poll());
//		}
//		
	
		
	}
}
