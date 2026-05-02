package dsa_pratice;
public class Number_of_Words {
//to return max num of words present ina given string sentences
	public static void main(String[] args) {
		
		String[] str= {"i love india","java programming","Mahesh babu"};
		
		/*{
			for (int i = 0; i < str.length; i++) {
		    int a=(counter(str[i]));
		    
		    if(temp<a)
		    	temp=a;
			}
			System.out.println(temp);
		}
	}
	public static int counter(String s) {
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==' ')
				count+=1;
		}
		return count;
	}
	*/
	//-------------->OR<--------------------
	String[] str1= {"i love india","java programming","Mahesh babu"};
	
	int ans=0;
	for(int i=0;i<str1.length;i++)
	{
		String temp=str1[i];
		int words=1;
		for(int j=0;j<temp.length();j++)
		{
			if(temp.charAt(j)==' ')
				words++;
				
		}
		 ans= Math.max(ans, words);
		
	}
	System.out.println(ans);
}
}














