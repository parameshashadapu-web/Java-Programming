package number_programs;

public class PrimeSmallLarge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int smallest=-1;
     int largest=-1;
     int lower=10;
     int upper=30;
    
     for(int i=lower;i<=upper;i++)
     {
    	 int count=0;
    	 for(int j=1;j<=i;j++)
    	 {
    		if(i%j==0) 
    			count++;
    	 }
    	 if(count==2) {
    		 if(smallest==-1)
    			 smallest=i;
    		 largest=i; 
    	 }
     }
     System.out.println(smallest);
     System.out.println(largest);
	}

}
