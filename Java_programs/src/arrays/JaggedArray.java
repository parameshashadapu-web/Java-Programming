package arrays;

public class JaggedArray {
public static void main(String[] args) {
//	int a[][]=new int [3][];
//	for(int i=0;i<a.length;i++) {
//		System.out.println(a[i]);
//	}
//	a[0]=new int[3];
//	a[1]=new int[1];
//	a[2]=new int[5];
//	for(int i=0;i<a.length;i++) 
//	{
//		for(int j=0;j<a[i].length;j++) {
//			System.out.print(a[i][j]+" ");
//		}
//		System.out.println();
//	}
	
	
	
	//PASCAL TRIANGLE USING JAGGED ARRAY
	
	int n=5;
	int a[][]=new int[n][];
	for(int i=0;i<a.length;i++)
	{
		 a[i]=new int [i+1];
		for(int j=0;j<a[i].length;j++) 
		{
			if(i==j || j==0)
				a[i][j]=1;
			else
				a[i][j]=a[i-1][j-1]+a[i-1][j];
			
		}

	}
	for(int i=0;i<a.length;i++) 
		{
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	
	
	
	//jagged array
//	int a[][]=new int[5][];
//	for(int i=0;i<a.length;i++)
//	{
//		a[i]=new int[i+1];
//		for(int j=0;j<a[i].length;j++)
//		{
//			if((i==0) || (i==j))
//           a[i][j]=1;
//			else
//			{
//			a[i][j]=a[i-1][j-1]+a[i-1][j];	
//			}
//			
//           System.out.println();
//		}
//	}	
//	for(int i=0;i<a.length;i++) {
//		for(int j=0;j<a.length;j++) {
//			System.out.print(a[i][j]+"  ");
//		}
//		System.out.println();
//	}
	
	
	
}
}
