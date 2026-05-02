package programming;

public class Test2 {
public static void main(String[] args) {

	/*
	String str="abc";
	int start=0;
	int end=str.length()-1;
	permutations(str,start,end);
}

private static void permutations(String str, int start, int end)
{
	if(start==end)
	{
		System.out.println(str);
		return;
	}
		for(int k=start;k<=end;k++)
		{
			String res=swap(str,start,k);
			permutations(res,start+1,end);
		}
	
}

private static String swap(String str, int i, int j) {
	if(i==j)
		return str;
	char[] ch=str.toCharArray();
	char temp=ch[i];
	ch[i]=ch[j];
	ch[j]=temp;
	return new String(ch);
}
*/
	
/*	
	int a[]= {1,1,23,445,443};
	int smallest=a[0];
	int secsmallest=a[0];
	for(int i=0;i<a.length;i++)
	{
		if(a[i]<smallest)
		{
			secsmallest=smallest;
			smallest=a[i];
		}
		else if(smallest==secsmallest || a[i]<secsmallest)
		{
			if(a[i]!=smallest)
				secsmallest=a[i];
		}
	}
	
	
	System.out.println(secsmallest);
	*/
	
	//armstrong
	/*
	int num=53;
	int temp=num;
	int count=0;
	int sum=0;
	while(num!=0)
	{
		num=num/10;
		count++;
	}
	int exp=count;
	num=temp;
	while(num!=0)
	{
		
		int digit=num%10;
		int power=1;
		for(int i=0;i<exp;i++)
		{
			power=power*digit;
		}
		sum=sum+power;
		num=num/10;
	}
	if(sum==temp)
		System.out.println("armstrong");
	else
		System.out.println("no ");
		*/
	
/*	
	int a[][]=new int[5][];
	for(int i=0;i<a.length;i++) {
		a[i]=new int[i+1];
		for(int j=0;j<a[i].length;j++)
		{
			if(i==j || j==0)
				a[i][j]=1;
			else
				a[i][j]=a[i-1][j-1]+a[i-1][j];
				
		}
	}
	for(int i=0;i<a.length;i++) 
	{
		for(int j=0;j<a[i].length;j++)
		{
			System.out.print(a[i][j]+" ");
		}
		System.out.println();
	}
	*/
	
	/*
	String str="i love my mom and dad";
	String a[]=str.split(" ");
	for(int i=0;i<a.length;i++)
	{
         if(palindrome(a[i]))
        		 System.out.println(a[i]);
	}	
}

private static boolean palindrome(String s) 
{
	if(s.length()==1) return true;

	int i=0;
	int j=s.length()-1;
	while(i<j)
	{
		if(s.charAt(i)!=s.charAt(j))
			return false;
		i++;
		j--;
	}
	return true;
	*/
	
	String str="hello welcome to india";
	String [] a=str.split(" ");
	String res="";
	for(int i=0;i<a.length;i++)
	{
	   if(i==0)
		   res+=reverse(a[i]);
	   else
		   res+=reverse(a[i])+" ";  
	}
	System.out.println(res);
	
}

private static String reverse(String s)
{
   	if(s.length()==1) return s;
   	String rev="";
   	for(int i=s.length()-1;i>=0;i--)
   	{
   		 rev+=s.charAt(i);
   	}
   	return rev;
}
}

























