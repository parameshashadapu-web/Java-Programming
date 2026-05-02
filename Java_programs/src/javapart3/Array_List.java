package javapart3;

import java.util.ArrayList;

public class Array_List {
public static void main(String[] args) {
	ArrayList a=new ArrayList();
	a.add(10);
	a.add(18.18);
	a.add(21);
	System.out.println(a);
    System.out.println(a.size());
    System.out.println(a.isEmpty());
    System.out.println(a.contains(10));
    
    ArrayList b=new ArrayList();
    b.add(20);
    b.addAll(a);
    System.out.println(b);
    System.out.println(b.size());
    System.out.println(b.containsAll(a));
    b.remove(1);
    System.out.println(b);
    b.removeAll(a);
    System.out.println(b);
    b.retainAll(a); //common elements in a ans b arraylist
    System.out.println(b);
    
	
}
}
