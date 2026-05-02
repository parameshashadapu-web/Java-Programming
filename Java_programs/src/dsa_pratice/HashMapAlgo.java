package dsa_pratice;

import java.util.HashMap;

public class HashMapAlgo {

	public static void main(String[] args) {
		
		//repeting elements count in an array
		
		HashMap<Integer, Integer> hm=new HashMap<Integer, Integer>();
		int arr[]= { 1,2,3,4,5,2,3,4 };
		
		for (int i = 0; i < arr.length; i++) {
			
			int n=arr[i];
			
			if(hm.containsKey(n)) {
				
				int prev=hm.get(n);
				hm.put(n, hm.get(n)+100);
			}
			else {
				hm.put(n, 100);
			}
			
		}
		
		for (int ele : hm.keySet()) {
			
			System.out.println(ele+"->"+hm.get(ele));
			
		}
		
	}
}	
/*		HashMap<Integer, Integer> hm=new HashMap<Integer, Integer>();
		System.out.println(hm);
		hm.put(2, 4);
		hm.put(3, 9);
		hm.put(4, 8);
		hm.put(3, 10);
		
		//get(key) it retrieves the data 
		int prev=hm.get(3);
		System.out.println(prev+5);
		
		System.out.println(hm.get(3));
		
		//contains it returns the boolean data 
		if (hm.containsKey(7)) System.out.println(true);
		else System.out.println(false);
		System.out.println("---------------");
		
		for(Integer ele:hm.keySet()) {
			System.out.println(ele+"->"+hm.get(ele));
			
		}
		
		int arr []= {5,6,7,8,9};
		for (int i = 0; i < arr.length; i++) {
			
			int n=arr[i];
			hm.put(n, 1);
		}
           System.out.println("---------------");
		
		for(Integer ele:hm.keySet()) {
			System.out.println(ele+"->"+hm.get(ele));
			
		}
	}
	
}*/
