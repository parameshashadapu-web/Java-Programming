package dsa_pratice;
public class Palindrome {
public static void main(String[] args) {
	String str="malayblam";
	boolean palindrome=true;
	for (int i = 0; i < str.length()/2; i++) {
		if(str.charAt(i) !=  str.charAt(str.length()-i-1))
		{
			System.out.println(i);
			//it will tell us the that the i is breaking the loop at a particular place
			palindrome=false;
			break;
		}
		
	}
	if(palindrome)
		System.out.println("palindrome");
	else
		System.out.println("not a palindorme");
}
}
