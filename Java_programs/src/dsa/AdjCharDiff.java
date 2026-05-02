package dsa;

import java.util.Iterator;

public class AdjCharDiff {
public static void main(String[] args) {
	String str="hello";
	int ans=0;
	for (int i = 0; i < str.length()-1; i++) {
		int a_ascii=str.charAt(i);
		int b_ascii=str.charAt(i+1);
		
		
		System.out.println(a_ascii+" "+b_ascii);
		int temp=Math.abs(a_ascii-b_ascii);
		ans=ans+temp;
		
	}
	System.out.println();
	System.out.println(ans);
	
}
}
