package number_programs;
import java.util.Scanner;
public class DaysMonth {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a year");
	int year=sc.nextInt();
	System.out.println("enter a MONTH");
	int month=sc.nextInt();
	switch(month)
	{
	case 1:
	case 3:
	case 5:
	case 7,8,10,12:System.out.println("31 days");
	break;
	case 4,6,9,11:System.out.println("30 days");
	case 2:if((year%4==0 || year%400==0) && year%100!=0) {
		System.out.println("29 days");
		break;
	
	}
	else {
		System.out.println("28 days");
	}
	default:System.out.println("enter a valid details");
	break;
	}
	}

}
