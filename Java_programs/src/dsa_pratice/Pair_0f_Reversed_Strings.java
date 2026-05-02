package dsa_pratice;
public class Pair_0f_Reversed_Strings {
public static void main(String[] args) {
	
	/*constraints:
	  words comsists of disntict strings
	  words[i] can be only lower case
	  words[i] length ==2
	  */
	String words[]= {"ab","cv","ba","vc","zz"};
	
	int ans=0;
	int n=words.length;
	
	for (int i = 0; i < words.length-1; i++) {
		
		String a=words[i];
		if(a.equals("0")) continue;
		
		for (int j = i+1; j < words.length; j++) {
			
			String b=words[j];
			//System.out.println(b);
			String revb=reverse(b);
			if(revb.equals(a)) {
				ans++;
				words[j]="0";
				break;
			}
		}
		
	}
	System.out.println(ans);
}

private static String reverse(String str) {
	
	String ans="";
	for(int i=str.length()-1;i>=0;i--) {
		ans+=str.charAt(i);
	
	}
	System.out.println(ans);
	return ans;
}	
}
	

/*	String str[]= {"cd","ac","dc","ca","zz"};
	int count=0;
	for(int i=0;i<str.length-1;i++)
	{
		String temp=str[i];
		String ans=piarStrings(temp);
		System.out.println(ans);
		
		if(str[i].equals("0"))
			continue;
		
	
		for(int j=i+1;j<str.length;j++)
		{
         if(str[j].equals(ans))
			{
				count++;
				str[j]="0";
			break;
			}
			
		}
		
	}
	System.out.println(count );
}

private static String piarStrings( String temp) {
	String ans="";
	for(int i=temp.length()-1;i>=0;i--)
	{
	   	ans+=temp.charAt(i);
	}
	return ans;
}
*/

//	
//	String arr[]= {"ac","gp","ca","pg","zz","ca"};
//	int count=0;
//
//	
//	for (int i = 0; i < arr.length; i++) {
//		String res="";
//		for(int j=arr[i].length()-1;j>=0;j--) {
//			 res+=arr[i].charAt(j);
//			
//		}
//		System.out.println(res);
//		System.out.println();
//		for (int j = i+1; j < arr.length-1; j++) {
//			if(arr[j].equals(res))
//			{
//				count++;
//				break;
//				
//			}
//		}
//
//	}
//	
//	
//	System.out.println(count);
//	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	String arr[]= {"ac","cv","ca","vc","zz"};
//	int count=0;
//	for(int i=0;i<arr.length;i++) {
//		//System.out.println(arr[i]);
//		String temp=arr[i];
//		System.out.println(temp);
//		String ans=reverse(temp);
//		for(int j=i+1;j<arr.length;j++) {
//			if(arr[j].equals(ans))
//				count++;
//		}
//		
//	}
//	System.out.println();
//	System.out.println(count);
//}
//
//private static String reverse(String temp) {
//	String ans="";
//	for(int i=temp.length()-1;i>=0;i--) {
//		ans+=temp.charAt(i);
//	}
//	return ans;
//}
//}
//}

















