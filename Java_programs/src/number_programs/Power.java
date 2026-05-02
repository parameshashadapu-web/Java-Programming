package number_programs;

public class Power {

	public static void main(String[] args) {
		int base=6;
		int exp=4;
		int power=1;
		for(int i=1;i<=exp;i++)
		{
			power=power*base;
		}
     System.out.println(power);
	}
}
