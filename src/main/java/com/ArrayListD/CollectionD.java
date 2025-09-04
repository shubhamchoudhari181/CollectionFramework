package com.ArrayListD;

import java.util.Collections;
import java.util.*;

public class CollectionD {
public static void main(String[] args) {
	ArrayList<String> l=new ArrayList();
	ArrayList<String> l1=new ArrayList();
	l1.add("Z");
	l1.add("A");
	l1.add("M");
	l1.add("K");
	l1.add("a");
	l.add("Z");
	l.add("A");
	l.add("M");
	l.add("K");
	l.add("a");
//	System.out.println("Before Sorting");
//	System.out.println(l);
//	Collections.sort(l);
//	System.out.println("After Sorting");
//	System.out.println(l);
//	System.out.println(Collections.binarySearch(l,"M"));
//	System.out.println(Collections.binarySearch(l,"Y"));
//	System.out.println("Before Sorting");
//	System.out.println(l1);
	Collections.sort(l1,new myComparator());
//	System.out.println("After Sorting ");
//	System.out.println(l1);
//	System.out.println(Collections.binarySearch(l1,"a",new myComparator()));
//	System.out.println(Collections.binarySearch(l1, "H",new myComparator()));
//	System.out.println(Collections.binarySearch(l1,"A"));
//	Collections.reverse(l);
//	System.out.println(l);
	Collections.reverse(l1);
	System.out.println(l1);
	Comparator c1=Collections.reverseOrder(new myComparator());
	Collections.sort(l1,c1);
	System.out.println(l1);
}
}
class myComparator implements Comparator<String>{
	public int compare(String s1,String s2){
		return s2.compareTo(s1);
	}
}
