package dsa;

public class JewelsDiamonds {
public static void main(String[] args) {
	String stones="aA";
	String diamonds="aAabbb";
	int count=0;
	
	
	for(int i=0;i<stones.length();i++) {
		System.out.println(stones.charAt(i));
		for( int j=0;j<diamonds.length();j++) {
			if(stones.charAt(i)==diamonds.charAt(j))
			{
				count++;
			}			
		}
	}	
	System.out.println(count);
}
}
