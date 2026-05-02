package dsa;

public class words_in_a_sentences {
public static void main(String[] args) {
	
	/*
	int temp=0;
	String str[]= {"i love India","hello","hello how r u","java programming"};
	for(int i=0;i<str.length;i++) {
		int c=words(str[i]);
		System.out.println(c);
		if(temp<c) {
			temp=c;
		}
//		System.out.println(temp);
	}
	System.out.println();
	System.out.println(temp);
}

private static int words(String string) {
	int count=0;
	for(int i=0;i<string.length();i++) {
           if(string.charAt(i) == ' ') {
        	count++;   
           }
		}
		return count+1;
	}	
}
*/
	String str[]= {"i love India","hello","hello how r u","java programming"};
	int count=0;
	for(int i=0;i<str.length;i++) {
		System.out.println(str[i]);
		int temp=0;
		for(int j=0;j<str[i].length();j++) 
		{
			
			if(str[i].charAt(j)==' ')
				temp++;
			
		}
		count=Math.max(count, temp);
	}
	System.out.println(count+1);
}
}
      

