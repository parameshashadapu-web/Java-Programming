package javapart3;

import java.util.PriorityQueue;

public class PQ {
public static void main(String[] args) {
	PriorityQueue<Integer> p=new PriorityQueue<Integer>();
	p.add(10);
	p.add(20);
	p.add(30);
	p.add(40);
	System.out.println(p.element());
	System.out.println(p.peek());
	System.out.println(p.poll());
	System.out.println(p.poll());
	System.out.println(p.remove(30));
}
}
