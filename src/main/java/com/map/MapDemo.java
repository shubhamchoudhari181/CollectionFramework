package com.map;
import java.util.*;
import java.util.Map.Entry;
public class MapDemo {
	public static void main(String args[]) {
		LinkedHashMap<String,Integer> m=new HashMap<String,Integer>();
		m.put("Shubham",200);
		m.put("Vrushabh",100);
		m.put("Akash",400);
		m.put("Deepak",60);
		System.out.println(m);
		System.out.println(m.put("Shubham", 500));
		System.out.println(m.values());
		System.out.println(m.entrySet());
		Set<Map.Entry<String, Integer>> s1=m.entrySet();
		Iterator<Entry<String, Integer>> itr=s1.iterator();
		System.out.println(itr.toString());
		while(itr.hasNext()) {
			Map.Entry <String,Integer>m1=(Entry<String, Integer>)itr.next();
			System.out.println(m1.getKey());
			if(m1.getKey().equals("Deepak")) {
				m1.setValue(2000);`	
 
			}
		}
	}
}
