package com.demo;
public class Employee implements Comparable<Employee> {
	private String name;
	private String department;
	private int salary;
	public Employee(String name, String department, int salary) {
		super();
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", department=" + department + ", Salary=" + salary + "]";
	}
	public int compareTo(Employee e) {
		 int deptCompare=this.department.compareTo(e.getDepartment());
		 int salaryCompare=Integer.compare(this.salary,e.getSalary());
		 int nameCompare=this.name.compareTo(e.getName());
		 if(deptCompare==0)
		 {
			 if(salaryCompare==0)
			 {
				 if(nameCompare==0)
				 {
					return 0; 
				 }
				 else
				 {
					 return nameCompare;
				 }
			 }
			 else
			 {
				 return salaryCompare;
			 }
		 }
		 else
		 {
			return deptCompare; 
		 }
		 
	}

}
