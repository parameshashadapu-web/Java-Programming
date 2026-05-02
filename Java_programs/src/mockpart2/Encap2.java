package mockpart2;
import java.util.Scanner;
public class Encap2 {
private String actor1="Prabhas";
private String actor2="Mahesh babu";
private String movie="lets go to movie";

public String getmovie() {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the actors name-1");
	String hero1=sc.nextLine();
	System.out.println("enter the actor name-2");
	String hero2=sc.nextLine();
	if(hero1.equals(actor1) || hero2.equals(actor2) )
	{
		return movie;
	}
	return "i won't come to movie";
}
}
