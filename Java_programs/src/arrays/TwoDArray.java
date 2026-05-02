package arrays;
import java.util.Scanner;
public class TwoDArray {
public static void main(String[] args) {
	
	
	//dynamic creation
//	Scanner sc=new Scanner(System.in);
//	System.out.println("enter numof rows");
//	int rows=sc.nextInt();
//	System.out.println("enter numof cols");
//	int cols=sc.nextInt();
//	
//	int a[][]=new int[rows][cols];
//	//default values
//	for(int i=0;i<rows;i++)
//	{
//		for(int j=0;j<cols;j++) {
//			System.out.print(a[i][j]+" ");
//		}
//		System.out.println();
//	}
//	
//	//intializing values
//	System.out.println("Intialize the values of arrray");
//	for(int i=0;i<rows;i++)
//	{
//		for(int j=0;j<cols;j++) {
//			a[i][j]=sc.nextInt();
//		}
//		System.out.println();
//	}
//	System.out.println("the intialized values of an array");
//	for(int i=0;i<rows;i++)
//	{
//		for(int j=0;j<cols;j++) {
//			System.out.print(a[i][j]+" ");
//		}
//		System.out.println();
//	}

	
	//static creation
//	
//	int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
//	for(int i=0;i<a.length;i++)
//	{
//		for(int j=0;j<a[i].length;j++)
//		{
//			System.out.print(a[i][j]+" ");
//		}
//		System.out.println();
//	}
//	
	
	
	//diagonal elements in an arrray
//	int sum=0;
//	int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
//	for(int i=0;i<a.length;i++)
//    {
//      for(int j=0;j<a[i].length;j++) {
//    	 if(i==j) {
//    		 sum=sum+a[i][j];
//    		 System.out.print(a[i][j]+" ");
//    	 }
////    	 else
////    	 {
////    		 a[i][j]=0;
////    		 System.out.print(a[i][j]+" ");
////    	 }
//      }
//      System.out.println();
//      }
//	System.out.println(sum);
	
	
	
	//trnaspose of amatrix

//	int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
//	for(int i=0;i<a.length;i++)
//	{
//			for(int j=0;j<a[i].length;j++)
//			{
//				System.out.print(a[i][j]+" ");
//		}
//			System.out.println();
//		}
//	
//	System.out.println();
//	System.out.println();
//	int b[][]=new int[a.length][a.length];
//	for(int i=0;i<a.length;i++)
//	{
//		for(int j=0;j<a[i].length;j++)
//		{
//			b[i][j]=a[j][i];
//		}
//	}
//	
//	for(int i=0;i<a.length;i++)
//	{
//			for(int j=0;j<a[i].length;j++)
//			{
//				System.out.print(b[i][j]+" ");
//		}
//			System.out.println();
//		}
//	
//	
//	for(int i=0;i<a.length;i++)
//	{
//			for(int j=0;j<a[i].length;j++)
//			{
//				if(a[i][j]==b[j][i])
//					System.out.print("yes  ");
//		}
//			System.out.println();
//		}
//	
	
	
	
//	
//	int a[][]={{1,2,3},{4,5,6},{7,8,9}};
//	int b[][]={{1,2,3},{4,5,6},{7,8,9}};
//	
//	int c[][]=new int[a.length][a.length];
//	for(int i=0;i<a.length;i++)
//	{
//		for(int j=0;j<a[i].length;j++)
//		{
//			c[i][j]=a[i][j]+b[i][j];
//		}
//		System.out.println();
//	}
//	
//	
//	
//	for(int i=0;i<a.length;i++)
//	{
//		for(int j=0;j<a[i].length;j++)
//		{
//	
//			System.out.print(c[i][j]+"   ");
//		}
//		System.out.println();
//	}

	
	int a[][]= {{1,1,1},{1,1,1},{1,1,1}};
	int b[][]= {{1,1,1},{1,1,1},{1,1,1}};
	int c[][]=new int[a.length][a.length];
	for(int i=0;i<c.length;i++)
	{
		for(int j=0;j<c.length;j++)
		{
			for(int k=0;k<c.length;k++)
			{
				c[i][j]+=a[i][k]*b[j][k];
			}
		}
	}
	for(int i=0;i<c.length;i++) {
		for(int j=0;j<c.length;j++)
		{
			System.out.print(c[i][j]+" ");
		}
		System.out.println();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}
