package Patterns;

public class TimePattern {
public static void main(String[] args) {
	int num=5;
	char ch='A';
	for(int i=1;i<=num;i++)
	{
		for(int j=1;j<=num;j++)
		{
			if((j>=i && i+j<=num+1) || (i>=j && i+j>=num+1))
				System.out.print(ch+++"  ");
			else
				System.out.print("  ");
		}
		System.out.println();
	}
}
}
