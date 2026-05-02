package programming;

public class Test {
private static Object swap;

public static void main(String[] args) {
	/*
	String str="i love mom and dad";
	String a[]=str.split(" ");
	for(int i=0;i<a.length;i++)
	{
		if(palindrome(a[i]))
		System.out.println((a[i]));
	}
}

    public static boolean palindrome(String s)
    {
    	if(s.length()==1)
    		return true;
    	int i=0;
    	int j=s.length()-1;
    	s=s.toLowerCase();
    	while(i<j)
    	{
    		if(s.charAt(i)!=s.charAt(j))
    			return false;
    		i++;
    		j--;
    	}
    	return true;
    }
    */
	
	
	
	//array words reverse
	/*
	String str="welcome to india";
	String a[]=str.split(" ");
	
	for(int i=0;i<a.length;i++)
	{
		System.out.print( reverse(a[i])+" ");
	}
	
}
public static String reverse(String s)
{
	if(s.length()==1) return s;
	s=s.toLowerCase();
	String res="";
	for(int i=s.length()-1;i>=0;i--)
	{
		res+=s.charAt(i);
	}
  return res;
}

	
	/*
	String str="abd";
	int start=0;
	int end=str.length()-1;
	permutations(str,start,end);
}

public static void permutations(String str, int start, int end) 
{
	if(start==end)
	{
		System.out.println(str);
		return;
	}
	for(int k=start;k<=end;k++) {
		String res=swap(str , start,k);
		permutations(res,start+1,end);
	}
	
}
public static String swap(String str,int i ,int j)
{
	if(i==j) return str;
	char ch[]=str.toCharArray();
	char temp=ch[i];
	ch[i]=ch[j];
	ch[j]=temp;
	 
	return new String(ch);
	}
	*/
	
	
	/*
	String str="abc";
	int start=0;
	int end=str.length()-1;
	permutations(str,start,end);
	
}

private static void permutations(String str, int start, int end) {
	if(start==end)
	{
		System.out.println(str);
		return;
	}
	for(int k=start;k<=end;k++)
	{
		String res=swap(str,start,end);
		permutations(res,start+1,end);
	}
}

private static String swap(String str, int i, int j) {
	if(i==j) return str;
	char ch[]=str.toCharArray();
	char temp=ch[i];
	ch[i]=ch[j];
	ch[j]=temp;
	
	return new String(ch);
}
*/
	
	//pascal triangle
	/*
	int size=5;
	int a[][]=new int[size][];
	for(int i=0;i<a.length;i++) 
	{
		a [i]=new int[i+1];
	  for(int j=0;j<a[i].length;j++)
	  {
		  if(j==0 || j==i)
			  a[i][j]=1;
		  else {
			  a[i][j]=a[i-1][j-1]+a[i-1][j];
		  }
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
	int a[][]= {{1,1,1},{1,1,1},{1,1,1}};
	int b[][]= {{1,1,1},{1,1,1},{1,1,1}};
	int c[][]=new int[a.length][b.length];
	for(int i=0;i<a.length;i++)
	{
		for(int j=0;j<b.length;j++)
		{
			for(int k=0;k<a.length;k++)
			{
				c[i][j]+=a[i][j]*b[i][j];
			}
		}
	}
	for(int i=0;i<c.length;i++)
	{
		for(int j=0;j<c.length;j++) {
			System.out.print(c[i][j]+" ");
		}
		System.out.println();
	}
	*/
	
	//smallest and sec smallest
	/*
	int a[]= {1,1,1,2,3,356,345,99};
	int smallest=Integer.MAX_VALUE;
	int secsmallest=Integer.MAX_VALUE;
	for(int i=0;i<a.length;i++)
	{
		if(a[i]<smallest)
		{
			secsmallest=smallest;
			smallest=a[i];
		}
		else if(a[i]>smallest && a[i]<secsmallest)
		{
			secsmallest=a[i];
		}
	}
	if(secsmallest==Integer.MAX_VALUE)
		System.out.println("no element found");
	else
	System.out.println(secsmallest);
	
	
	
	//largest and sceond largest
	int a1[]= {1,1,1,2,3,356,345,345,99};
	int largest=Integer.MIN_VALUE;
	int seclargest=Integer.MIN_VALUE;
	for(int i=0;i<a1.length;i++)
	{
		if(a1[i]>largest)
		{
			seclargest=largest;
			largest=a1[i];
		}
		else if(a1[i]<largest && a1[i]>seclargest)
		{
			seclargest=a1[i];
		}
	}
	if(seclargest==Integer.MAX_VALUE)
		System.out.println("no element found");
	else
	System.out.println(seclargest);
	*/
	
	
	//factorial suing recursion
	/*
	int num=5;
	System.out.println(fact(num));
}
public static int fact(int num)
{
	if(num==1 || num==0)
	return 1;
	return num*fact(num-1);
	}
	*/
	
	String str="welcome to india";
	String a[]=str.split(" ");
	for(int i=a.length-1;i>=0;i--)
	{
		System.out.print(a[i]+" ");
	}
	
}
}

















































