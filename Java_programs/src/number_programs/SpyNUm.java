package number_programs;

public class SpyNUm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=123;
		int sum=0;
		int product=1;

		while(num!=0)
		{
//			int sum=0;
//			int product=1;
           int digit=num%10;
			sum=sum+digit;
			product=product*digit;
			num=num/10;
	
		}
		
		System.out.println(sum);
		System.out.println(product);
		if(sum==product) {
			System.out.println("spy num");
		}
	}

}
