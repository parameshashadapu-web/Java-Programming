package dsa;

public class Reverse_word_pairs {
public static void main(String[] args) {
	String str[]= {"ac","da","ad","zz"};
	int count=0;
	for(int i=0;i<str.length;i++) {
		String temp=str[i];
		
        String ans=reverse(temp);
	
//        System.out.println(temp);
//    System.out.println(ans);
	    for(int j=i+1;j<str.length;j++) {
	    	if(str[j].equals(ans)) count++;
	    }
	
		}
	System.out.println(count);
}	//System.out.println(count);


private static String  reverse(String string) {
	String ans="";
	for(int i=string.length()-1;i>=0;i--) {
		ans+=string.charAt(i);
	}
	//System.out.println(ans);
	return ans;
	
}
}
