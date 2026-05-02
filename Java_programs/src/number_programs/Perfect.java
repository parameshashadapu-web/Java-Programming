package number_programs;

public class Perfect {
public static void main(String[] args) {
	int num=6;
	int sum=0;
	for(int i=1;i<=num/2;i++)
	{
		if(num%i==0) 
			sum=sum+i;
	}
		System.out.println(sum);
		if(num==sum)
			System.out.println("perfect number");
}
}
