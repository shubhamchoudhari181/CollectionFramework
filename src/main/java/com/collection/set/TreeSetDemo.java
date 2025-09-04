package com.collection.set;
import java.util.TreeSet;
import java.util.Comparator;
class Employee implements Comparable<Employee>{
	private String name;
	private int id;
	private Department dept;
	
	public Employee( int id,String name, Department dept) {
		super();
		this.name = name;
		this.id = id;
		this.dept = dept;
	}
	
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", dept=" + dept + "]\n";
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	public int compareTo(Employee e) {
		Department obj1=this.getDept();
		Department obj2=e.getDept();
		Integer i1=obj1.getId();
		Integer i3=obj2.getId();
		return i1.compareTo(i3);
		
	}
}
class Department{
	private String name;
	private int id;
	private Address address;
	
	public Department(String name, int id, Address address) {
		super();
		this.name = name;
		this.id = id;
		this.address = address;
	}
	
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public String getName() {
		return name;
	}
	public int getId() {
		return id;
		
	}
	public void setName() {
		this.name=name;
	}
	public void setId() {
		this.id=id;
	}

	@Override
	public String toString() {
		return "Department [name=" + name + ", id=" + id + ", address=" + address + "]";
	}
	
}
class Address
{
	private String street;
	private int pincode;
	public Address(String street, int pincode) {
		super();
		this.street = street;
		this.pincode = pincode;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [street=" + street + ", pincode=" + pincode + "]";
	}
	
	
}

public class TreeSetDemo {
	public static void main(String args[]) {
		Address a=new Address("Ambegaon", 411041);
		Department sales=new Department("Sales",101,a);
		Department account=new Department("ACC",100,a);
		Department it=new Department("IT",111,a);
		Department hr=new Department("HR",1,a);
		
		Employee e1=new Employee(101,"Gaurav",sales);
		System.out.println(e1.getDept().getAddress().getPincode());
		Employee e2=new Employee(102,"Akash",it);
		Employee e3=new Employee(104,"Shubham",hr);
		Employee e4=new Employee(103,"Shrikant",account);
		Employee e5=new Employee(100,"Raj",sales);
		TreeSet <Employee> t=new TreeSet<Employee>();
		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		t.add(e5);
		System.out.println(t);
	
	}
}
