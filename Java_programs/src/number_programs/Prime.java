package number_programs;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int num=61;
    int count=0;
    for(int i=1;i<=num;i++)
    {
    	if(num%i==0)
    	{
    		count++;
    	}
    }
    	
    	if(count==2)
    		System.out.println("prime number");
    
    	else
    		System.out.println("not a prime num");
	}

}
