package dsa;

public class Xfinalvalue {
public static void main(String[] args) {
	String str[] = {"--x","x++","++x","x++"};
	int ans=0;
	for(int i=0;i<str.length;i++) {
		
		if(str[i].equals("x++") || str[i].equals("++x")) {
			ans=ans+1;
		}
		if(str[i].equals("x--") || str[i].equals("--x")) {
			ans=ans-1;
		}
		System.out.println(ans);
	}
	System.out.println();
	System.out.println(ans);
}
}
