package dsa;

public class ReplaceChar {
public static void main(String[] args) {
	String str="1.1.1.1";
	String ans="";
	for(int i=0;i<str.length();i++) {
//		System.out.print(str.charAt(i));
		if(str.charAt(i) == '.') {
			ans+="[.]";
		}
		else {
			ans+=str.charAt(i);
		}
	}
	System.out.println(ans);
}
}
