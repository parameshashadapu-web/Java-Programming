package javapart3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Arraylist_for {
public static void main(String[] args) {
	
	//for loop traversing 
	ArrayList<Integer> a=new ArrayList<Integer>();
	a.add(10);
	a.add(20);
	a.add(30);
	a.add(40);
	a.add(50);
	for(int i=0;i<a.size();i++) {
		System.out.println(a.get(i));
	}
	System.out.println();
	
	//for each loop
	ArrayList<String> b=new ArrayList<String>();
	b.add("Virat");
	b.add("Siraj");
	b.add("Dhoni");
	b.add("Rohit");
	/*
	for(String ele:b) {
		System.out.println(ele);
	}
	*/	
	
	Iterator<String> i=b.iterator();
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
	System.err.println();
	ListIterator<String> li=b.listIterator(b.size());
	while(li.hasPrevious()) {
		System.out.println(li.previous());
	}
	System.err.println();
	ListIterator<String> l=b.listIterator();
	while(l.hasNext()) {
		System.out.println(l.next());
	}
	
	
}
}
