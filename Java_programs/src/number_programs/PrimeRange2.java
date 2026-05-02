package number_programs;
public class PrimeRange2 {
    public static void main(String[] args) {
		
	int upper=10;
	int smallest=0;
	int largest=0;
	int lower=1;
	
	for(int i=lower;i<=upper;i++)
	{
		int count=0;
		for(int j=1;j<=i;j++)
		{
			if(i%j==0)
				count++;
		}
		if(count==2)
		{
			if(smallest==0)
				smallest=i;
			largest=i;
		}
	}
	System.out.println(smallest);
	System.out.println(largest);

}
}