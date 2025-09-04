package com.map;
import java.util.*;
public class IdenHashMapDemo {
	public static void main(String args[]) throws Exception{
		WeakHashMap m=new WeakHashMap();
		Temp t=new Temp();
		
		m.put(t,90);
		System.out.println(m);
		t=null;
		System.gc();
//		System.out.println(s1==s2);
//		System.out.println(s1.equals(s2));;
		Thread.sleep(1000);
		System.out.println(m);
	}
}
class Temp {
	
	public String toString() {
		return "Temp";
	}
	public void finalize() {
		System.out.println("Finalize is called");
	}
}