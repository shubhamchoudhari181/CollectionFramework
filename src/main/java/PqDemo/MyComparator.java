package PqDemo;
import java.util.*;
public class MyComparator implements Comparator<Employee>{
	public int compare(Employee e1,Employee e2) {
		String s1=e1.getName();
		String s2=e2.getName();
		return s1.compareTo(s2);
	}
}
