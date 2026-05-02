package dsa;

public class VariableAfterPerformingOPer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String[] s= {"x++","--x","x++","x++","x++"};
		System.out.println( solution1.method(s));
		}
     class solution1{
    	 public static int method(String[] s)
    	 {
    		
    			int ans=0;
    			for(int i=0;i<s.length;i++)
    			{
    				String temp=s[i];
    				if(temp.equals("x++") || temp.equals("++x"))
    				ans=ans+1;
    				if(temp.equals("x--") || temp.equals("--x"))
    				ans=ans-1;
    			}
    			    		return ans; 
    	 }
     }
}
