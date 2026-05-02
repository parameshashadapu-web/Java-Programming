package number_programs;

public class ReverseNum {
	public static void main(String[] args) {
		int num=123;
		int rev=0;
		int temp=num;
		while(num!=0)
		{
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		System.out.println(rev);
		if(temp==num)
			System.out.println("palindrome");
		else
			System.out.println("not");
	}

}

