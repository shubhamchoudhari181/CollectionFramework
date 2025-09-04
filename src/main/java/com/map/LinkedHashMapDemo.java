package com.map;
import java.util.*;
public class LinkedHashMapDemo {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> m=new LinkedHashMap<Integer,String>(10,75,true);
		m.put(101, "Shubham");
		m.put(99,"Vrushabh");
		m.put(110,"Akash");
		m.put(120, "Chaitanya");
		m.put(111, "Shri");
		System.out.println(m);
		System.out.println(m.get(99));
		System.out.println(m);
	}
}
