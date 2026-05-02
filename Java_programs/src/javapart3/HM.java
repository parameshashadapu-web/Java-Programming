package javapart3;

import java.util.HashMap;

public class HM {
public static void main(String[] args) {
	HashMap<Integer, String> h=new HashMap<Integer, String>();
	h.put(18, "Virat");
	h.put(46, "Rohit");
	h.put(1, "Rahul");
	h.put(17, "ABD");
	h.put(7, "Dhoni");
	/*System.out.println(h.containsKey(17));
	System.out.println(h.remove(7));
	System.out.println(h.size());
	System.out.println(h);*/
	for(Integer key:h.keySet()) {
		System.out.println(key+"-->"+h.get(key));
	}
	
}
}
