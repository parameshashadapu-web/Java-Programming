package javapart3;

import java.util.TreeSet;


public class Treeset {
public static void main(String[] args) {
	
	Shoe s1=new Shoe("redtapw", 2000);
	Shoe s2=new Shoe("puma", 4000);
	Shoe s3=new Shoe("nike", 10000);
	TreeSet<Shoe> t=new TreeSet<Shoe>();
	t.add(s1);
	t.add(s2);
	t.add(s3);
	for(Shoe ele:t) {
	System.out.println(ele);
     }
}
}
