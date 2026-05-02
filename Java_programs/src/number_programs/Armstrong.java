package number_programs;

public class Armstrong {
public static void main(String[] args) {
	int count=0;
	int num=1;
	int sum=0;
	int temp=num;
//	while(num!=0) 
//	{
//		num=num/10;
//		count++;
//	
//    }
//	int exp=count;
//	while(num!=0)
//	{
//	int base=num/10;
//	int power=1;
//	for(int i=1;i<=exp;i++)
//	{
//		power=power*base;
//    }
//	sum=sum+power;
//	}
//	
//	if(sum==temp)
//		System.out.println("armstrong");
//	else
//		System.out.println("not");
	
	
	while(num!=0)
	{
		num=num/10;
		count++;
		
	}
	num=temp;
	
	int ex=count;
	while(num!=0)
	{
		int digit=num%10;
		int power=1;
		for(int i=0;i<ex;i++) {
			power=power*digit;
		}
		sum=sum+power;
		num=num/10;
	}
	
	
	if(sum==temp)
		System.out.println("armstrong");
	else
		System.out.println("not");
	
}

}
