package number_programs;

import java.util.Scanner;

public class Reverse_length_by_two {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int num=sc.nextInt();
	int rev=0;
	int count=0;
	int temp=num;
	while(num!=0)
	{
		num/=10;
		count++;
	}
	num=temp;
	System.out.println(count);
//	System.out.println(num);
	for(int i=0;i<count/2;i++) {
		int digit=num%10;
		rev=rev*10+digit;
		num=num/10;
	}
	System.out.println(rev);
	
	int rev1=0;
	while(rev!=0)
	{
		int digit1=rev%10;
		rev1=rev1*10+digit1;
		rev=rev/10;
	}
	System.out.println(rev1);
//	System.out.println(num);
	int  ans=0;
	int ten=1;
	for(int i=0;i<count/2;i++)
	{
		ten=ten*10;
	}
	//System.out.println(ten);
	ans=rev1*ten+num;
    System.out.println(ans);	
}
}
