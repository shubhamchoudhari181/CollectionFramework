package com.collection.set;

public class Teacher {
	private String name;
	private int t_id;
	public Teacher(String name, int t_id) {
		super();
		this.name = name;
		this.t_id = t_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getT_id() {
		return t_id;
	}
	public void setT_id(int t_id) {
		this.t_id = t_id;
	}
	@Override
	public String toString() {
		return "Teacher [name=" + name + ", t_id=" + t_id + "]";
	}
	
	
}
