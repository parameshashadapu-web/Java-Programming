package Patterns;

public class RhombusPatt {
public static void main(String[] args) {
	int num=3;
	for(int i=1;i<2*num;i++)
	{
		for(int j=0;j<2*num;j++)
		{
			if(i+j>num && j-i<num && i+j<3*num && i-j<num)
				System.out.print(i+" ");
			else
				System.out.print("  ");
		}
		System.out.println();
	}
}
}
