package Patterns;

public class NumProg2 {
public static void main(String[] args) {
	int num=5;
	for(int i=1;i<=num;i++) {
		int n=i;
		int m=0;
		for(int j=1;j<=num;j++)
		{
			if(j%2!=0)
			{
				System.out.print(n+"  ");
				n=n+2*num;
			}
			else {
				m=j*num-i+1;
				System.out.print(m+"  ");
			}
		}
		System.out.println();
	}

}
}