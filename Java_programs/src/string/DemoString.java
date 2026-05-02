package string;

public class DemoString {

public static void main(String[] args) {
//	String s1=new String("java");
////			s1="java";
//	String s2=new String("program");
////	s2="program";
//	String s3=new String("java");
////	s3="java";
//	System.out.println(s1==s3);
//	System.out.println(s1.equals(s3));
	
/*	
	//string functions
	String s1="java";
	String s2="proagrammer";
	
	
	//s.charAt()
	System.out.println(s1.charAt(2));
	
	//indexof
	System.out.println(s2.indexOf('r'));
	
    //substr
	System.out.println(s2.substring(0,3));
	
	//isEmpty
	System.out.println(s1.isEmpty());
	
	//contains
	System.out.println(s1.contains(s2));
	
	//concat
	System.out.println(s1.concat(s2));
	
	*/
	
	//read characters present in a given string
/*	String str="JavaProgrammer";
	
	for(int i=0;i<str.length();i++)
	{
		System.out.print(str.charAt(i)+" ");
	}
*/	
	
	//digits present ina given string and its sum

   /*  String str="JavaProgrammer@1234";
	int sum=0;
	for(int i=0;i<str.length();i++)
	{
	  char ch=str.charAt(i);
		if(ch>='0' && ch<='9') {
			ch-=48;
			sum=sum+ch;		
		}
			
	}		
	System.out.print(sum);
	*/
	
	
	
	//cover to upper case		

  /*  String str="JavaProgrammer@1234";
    String res="";
	
	for(int i=0;i<str.length();i++)
	{
	  char ch=str.charAt(i);
		if(ch>='a' && ch>='z')
		{
			ch-=32;
			res+=ch;	
		}
		else
		 ch+=ch;
	}		
   System.out.println(res);
	*/	
	
	
	
	//to lower caase
	
/*	String str="JavaProgrammer@1234";
    String res="";
	
	for(int i=0;i<str.length();i++)
	{
	  char ch=str.charAt(i);
		if(ch>='A' && ch<='Z')
		{
			ch+=32;
			res+=ch;	
		}
		else
		 res+=ch;
	}		
   System.out.println(res);
	*/
	
	
	//read vowels ina given string
/*	String str="Java Program";
	str=str.toLowerCase();
	int vowelscount=0;
	int conscount=0;
	for(int i=0;i<str.length();i++)
	{
		char ch=str.charAt(i);
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
        	System.out.println(ch);
        	vowelscount++;
        }else
        {
        	conscount++;
        }
		  
	}
	System.out.println(conscount);
	System.out.println(vowelscount);
	
	*/
	
	
	
	//reversing an array
	/*	String str="Param";
		String res="";
	    for(int i=str.length()-1;i>=0;i--)
	    {
	    	char ch=str.charAt(i);
	    	res+=str.charAt(i);
	    }
	
	System.out.println(res);
*/	
	
	
	
	
	
	
	
	
	
	//reverse of a string 
/*	String str="Param";
	String res="";
    for(int i=0;i<str.length();i++)
    {
    	char ch=str.charAt(i);
    	res+=str.charAt(str.length()-1-i);
    }

System.out.println(res);


	
	
	*/
	
	
//palindrome or not	
	
/*	String str="Markram";
	str=str.toLowerCase();
	int i=0;
	int j=str.length()-1;
	boolean flag=true;
	while(i<j)
	{
		if(str.charAt(i)!=str.charAt(j)) 
		{
			flag=false;
			break;
		}
	   i++;
	   j--;
	}
	if(flag)
    System.out.println("palindrome");	
	else
	System.out.println("not a palindrome");
*/	
	
	
	/*
	String str="MALAYALAM";
	System.out.println(palindrome(str));
	
	
}
	public static boolean palindrome(String str)
	{
		
		String res="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
		  char ch=str.charAt(i);
		  res+=ch;
		}
		System.out.println(str);
		System.out.println(res);
		if(str.equals(res))
		return true;
		else
			return false;
	}
	
	*/
	
	
	//replacing char ina given string
	/*
	String str="java";
	String res="";
	
	char ch='a';
	char n='$';
	
	for(int i=0;i<str.length();i++)
	{
		char p=str.charAt(i);
		if(str.charAt(i)==ch) {
			res+=n;
					
		}
		else {
			res+=p;
		}
		
	}
	System.out.println(res);
	*/
	
//balanced string or not
	
	
	/*
	String str="{{()([])}";
	System.out.println(balanced(str));
	if(balanced(str))
	System.out.println("balanced String");
	else
		System.out.println("not");
		
}
	
	
	public static boolean  balanced(String str)
	{
		if(str.length()%2!=0)
		return false;
		while(true)
		{
			int oldlength=str.length();
			str=str.replace("{}", "");
			str=str.replace("()", "");
			str=str.replace("[]", "");
		    int newlength=str.length();
		    if(oldlength==newlength)
		    	break;
		}
		return str.length()==0;
	}
	
	
	*/
	
	
	//freq of characters
	/*
	String str="abcabcacddf";
	for(int i=0;i<str.length();i++)
	{
		int freq=0;
		for(int j=0;j<str.length();j++)
		{
		if(str.charAt(i)==str.charAt(j))
		freq++;
		}
		System.out.println(str.charAt(i)+"--->"+freq);
	}
	
	*/
	
	
/*
	String str="abcabcacddf";
	int minfreq=str.length();
	char minchar=' ';
	for(int i=0;i<str.length();i++)
	{
		int freq=0;
		for(int j=0;j<str.length();j++)
		{
		if(str.charAt(i)==str.charAt(j))
		freq++;
		}
		if(freq<minfreq)
		{
			minfreq=freq;
			minchar=str.charAt(i);
		}
	}
    
	
	System.out.println(minfreq +" -->"+minchar);
		*/
	
	
	
	
	
	//max occurance of acharacter
	/*String str="abcdanc";
	int maxfreq=0;
	char maxchar=' ';
	
	for(int i=0;i<str.length();i++)
	{
		int freq=0;
		for(int j=0;j<str.length();j++)
		{
			if(str.charAt(i)==str.charAt(j))
			{
				freq++;
			}
			if(freq>maxfreq)
			{
				maxfreq=freq;
				maxchar=str.charAt(i);
			}
		}
	}
	
	
	
	System.out.println(maxfreq+"   "+maxchar);
	
	
	*/
	/*
	String str="java";
	System.out.println(str);
	System.out.println(str.length());
	char ch[]=str.toCharArray();
	System.out.println(ch.length);
	for(char c : ch)
	{
		System.out.println(c);
	}
	String str2="we love java";
	String arr[]=str2.split(" ");
	System.out.println(arr.length);
			
	for(String s:arr)
	{
		System.out.println(s);
	}
	
	*/
	
	
	/*
	String str="JAVA";
	String res="";
	char oldchar='A';
	char newchar='$';
	for(int i=0;i<str.length();i++)
	{
		if(oldchar!=str.charAt(i))
		{
			res+=str.charAt(i);
		}
		else
		{
			res+=newchar;
		}
	}
	
	System.out.println(res);
	*/
	
	
	
	//reverse a string word wise
	
	/*
	String str="wlecome to India";
	System.out.println(str);
	String res="";
	String [] arr=str.split(" ");
	for(int i=arr.length-1;i>=0;i--)
	{
		res+=arr[i]+" ";
	}
	
	System.out.println(res);
	*/
	
	
	
	/*
	String str="Mon";
	System.out.println(palindrome(str));
	if(palindrome(str))
	System.out.println("palindrome");
	else
	System.out.println("no");	
	
}
	
	public static boolean palindrome(String str)
	
	{
		String str1=str.toLowerCase();
		int i=str1.charAt(0);
		int j=str1.charAt(str1.length()-1);
		
		while(i<j)
		{
			//if(str1.charAt(i)!=str1.charAt(j))
			if(i!=j)
				return false;
			i++;
			j--;
		}
		return true;
	}	
	
	*/
	
	
	//palindrome words in an array
	/*
	String str="I love my MOM and dad";
	String str1=str.toLowerCase();
	System.out.println(str1);
	String [] arr=str1.split(" ");
	for(int i=0;i<arr.length;i++)
	{
		if(palindrome(arr[i]))
			System.out.println(arr[i]);
	}
	
	
}
    
    public static boolean palindrome(String s)	
    {
    	
    	int i=0;
    	int j=s.length()-1;
    	if(s.length()==1) return true;
    	while(i<j)
    	{
    		if(s.charAt(i)!=s.charAt(j))
    		{
    			
    			return false;
    		}
    		i++;
    		j--;
    	}
		return true;
    	
    }
	*/
	
	/*
	
	String str="hello";
	print(str,0);
}
	
	public static void print(String str,int index)
	{
		if(index<0 || index>str.length()-1)
		{
			return;
		}
		System.out.println(str.charAt(index));
		print(str, ++index);
	}
	
	
	*/
	
	
	
	//factorial using recursion
	/*
	int num=5;
	System.out.println(fact(num));
}
 public static int fact(int num)
 {
	 if(num==1 || num==0)
		 return 1;
	 return num+fact(num-1);
 }
	*/
	
	
	
	//reverse of a string using recursion
	/*
	String str="hello";
	System.out.println(reverse(str));
}
     public static String reverse(String str)	
     {
    	 if(str.length()==1 || str==null)
    		 return str;
    	 return reverse(str.substring(1))+str.charAt(0);
     }
     
	*/
	

	/*
	String str="param";
	int i=1;
	int j=3;
	System.out.println(swap(str,i,j));
	
}

public static String swap(String str,int i ,int j) 
{
	 if(i==j || str.length()==1)
		 return str;
	 char ch[]=str.toCharArray();
	 char temp=ch[i];
	 ch[i]=ch[j];
	 ch[j]=temp;
	return new String(ch);
			
}
*/

	
	// palindrome words ina given string
/*
	String str="i love mom and dad";
	String  [] arr=str.split(" ");
	
	for(int i=0;i<arr.length;i++)
	{
	
		if(palindrome(arr[i]))
           System.out.println(arr[i]);

		
	}
	
}
*/
	
	/*
	public static boolean palindrome(String s)
	{
		if(s.length()==1) return true;
		s=s.toLowerCase();
		int i=0;
		int j=s.length()-1;
		while(i<j)
		{
			if(s.charAt(i)!=s.charAt(j))
				return false;
			i++;j--;
			
		}
		return true;
		
	}
	
	
	*/
	
	
	
	
	/*
	String str="i love java";
	String[] a=str.split(" ");
	String res=" ";
	
	for(int i=a.length-1;i>=0;i--)
	{
		res+=a[i];
	}
	
	
	
	System.out.println(res);
	*/
	
	
	//to print words in reverse order ofa string
	
	String str="i love mom and dad";
	String  [] arr=str.split(" ");
	
	for(int i=0;i<arr.length;i++)
	{
		System.out.print(reverse(arr[i])+" ");
	}
}
	
	
	public static String reverse(String s) {
		if(s.length()==1) return s;
		String res="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			res+=s.charAt(i);
		}
		return res;
	}

	
	
	
	
	
	//swaping char accoring to the given input vales
	
	/*
	String str="abc";
	int i=1;
	int j=0;
	System.out.println(swap(str , i ,j));
}
	
	
	
	
	public static String swap(String str,int i,int j) {
		
		if(i==j || str.length()==0)
		return str;
		char ch[]=str.toCharArray();
		char temp=ch[i];
		ch[i]=ch[j];
		ch[j]= temp;
		return new String(ch);
	}
	*/
	
	/*
	String str="abc";
	int start=0;
	int end=str.length()-1;
	permutations(str,start,end);	
	
}
	
	
	public static void permutations(String str,int start ,int end)
	{
		if(start==end || str.length()==1)
		{
			System.out.println(str);
			return;
		}
	
		for(int k=0;k<str.length();k++) {
	    String	res=swap(str,start,k);	
		permutations(res,start+1,end);
		}
	}
	
	
	
	
	public static String swap(String str,int i ,int j)
	{
		if(i==j || str.length()==1)
		return str;
		char ch[]=str.toCharArray();
		char temp=ch[j];
		ch[i]=ch[j];
		ch[j]=temp;
		return new String(ch);
	}
	
	*/
	
	/*
	
	
	String str="abc";
	int start=0;
	int end=str.length()-1;
	perm(str,start,end);
}

public static void perm(String str, int start, int end)
{
	if(start==end)
	{
		System.out.println(str);
		return;
	}
	for(int k=0;k<str.length();k++)
	{
		String res=swap(str,start,k);
		perm(res,start+1,end);
	}
}
    	
	
	public static String swap(String str,int i ,int j)
	{
		if(i==j)
			return str;
		char ch[]=str.toCharArray();
		char temp=ch[j];
		ch[i]=ch[j];
		ch[j]=temp;
		return new String(ch);
	}	
	
	
	*/
	
	
	
	

}
