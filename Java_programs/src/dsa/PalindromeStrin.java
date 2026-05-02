package dsa;

public class PalindromeStrin {

	public static void main(String[] args) {
		
//		String p="pap";
//		String s="";
//		
//		for(int i=p.length()-1;i>=0;i--)
//		{
//			s=s+p.charAt(i);
//			
//		}
//		System.out.println(s);
//		if(p.equals(s))
//			System.out.println("palindrome");
//		else
//			System.out.println("not");
//			}

		String p="param";
		String s="";
		boolean palindrome=true;
		int n=p.length();
		for(int i=0;i<n/2;i++)
		{
			if(p.charAt(i)!=p.charAt(n-1-i))
			{
				palindrome=false;
				break;
			}
		}
		if(palindrome)
			System.out.println("palindrome");
		else
			System.out.println("not a palindrome");
		}

}  