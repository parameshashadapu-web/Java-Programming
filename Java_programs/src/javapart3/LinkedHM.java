package javapart3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

public class LinkedHM {
public static void main(String[] args) {
	LinkedHashMap<String, String>l=new LinkedHashMap<String, String>();
	l.put("A", "a");
	l.put("B", "b");
	l.put("C", "c");
	Set<String> s=l.keySet();
	for(String key:s) {
		System.out.println(key+"-->"+l.get(key));
		
	}
}
}
