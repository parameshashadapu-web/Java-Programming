package dsa_pratice;
import java.util.Iterator;
//reversing an array and palindrome program
public class ReverseString {
public static void main(String[] args) {
	String str="boob";
	String ans="";
	for (int i = str.length()-1; i >= 0; i--) {
		ans+=str.charAt(i);
	}
	System.out.println(ans);
	if(str.equals(ans)) 
		System.out.println("palindrome");
	else 
    System.out.println("not a palindrome");
}
}
