package plaiyng_with_objects;

public class PrimeRange {
public static void main(String[] args) {
	int lower=10;
	int upper=30;
	
	for(int i=lower;i<=upper;i++) 
	{
      int count=0;
      for (int j = 1; j <=i; j++) 
      {
    	  if(i%j==0)
    		  count++; //<3
		
     	}
      if(count==2)
    	  System.out.println(i);
	}
}
}
