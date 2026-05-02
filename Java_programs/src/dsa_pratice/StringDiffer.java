package dsa_pratice;
public class StringDiffer {
public static void main(String[] args) {
	String s="hello";
	int sum=0;
	for (int i = 0; i < s.length()-1; i++) 
	{
	   int a=s.charAt(i);
	   int b=s.charAt(i+1);
	   sum=sum+Math.abs(a-b);
		
	}
	System.out.println(sum);
}
}
