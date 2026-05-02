package arrays;

public class ArrayRotation {
	public static void main(String[] args) {
		
//		int a[]= {1,2,3,4,5,6};
//		int b[]=new int[a.length];
//		int j=0;int input=2;
//		for(int i=input;i<a.length;i++) {
//			b[j]=a[i];
//			j++;
//		}
//		for(int i=0;i<input;i++) {
//			b[j]=a[i];
//			j++;
//		}
//		for(int k=0;k<b.length;k++)
//		{
//		 System.out.print(b[k]+" ");
//		 
//		}
		
//		
//		int a[]= {1,2,3,4,5,6};
//		int i=0;
//		int j=a.length-1;
//		while(i<j)
//		{
//			int temp=a[i];
//			a[i]=a[j];
//			a[j]=temp;
//			i++;
//			j--;
//		}
//		for(int k=0;k<a.length;k++) {
//			System.out.println(a[k]);
//		}
		
		
		
		//swapping odd index array
//		int a[]= {1,2,3,4,5,6,7,8};
//		int i=1;
//		while(i+2<a.length)
//		{
//			int temp=a[i];
//			a[i]=a[i+2];
//			a[i+2]=temp;
//			i+=4;
//		}
//		for(int j=0;j<a.length;j++) {
//			System.out.println(a[j]);
//		}
//		
		
		//Smallest|largest  element in an array
		
//		int a[]= {1,2,3,4,5,6};
//		int smallest=a[0];
//		for(int i=0;i<a.length;i++)
//		{
//			if(a[0]<a[i])
//				smallest=a[i];
//		}
//		System.out.println(smallest);
//		
		
		//second smallest
//		int a[]= {1,1,2,3,4,5,6};
//		int small=a[0];
//		int secsmall=a[0];
//		for(int i=0;i<a.length;i++)
//		{
//			if(small>a[i])
//			{
//				secsmall=small;
//				small=a[i];
//			}
//			else if(secsmall > a[i] || small==secsmall) {
//				if(secsmall !=a[i])
//					secsmall=a[i];
//					
//			}
//	     }
//		System.out.println(secsmall);
		
		
		
		
		//largest number and sec largest number
		int a[]= {1,2,2,3,4,5,6};
		int largest=a[0];
		int seclargest=a[0];
		for(int i=0;i<a.length;i++)
		{
			if(largest<a[i]) 
			{
				seclargest=largest;
				largest=a[i];
			}
			else if(seclargest > a[i] || largest==seclargest) {
				if(largest!=a[i])
				{
					seclargest=a[i];
				}
			}
		}
		System.out.println(seclargest);
		
		
		
		//second smallest
		int b []= {1,1,2,3,4,5,6};
		int smallest=b[0];
		int secsmallest=a[0];
		for(int i=0;i<b.length;i++)
		{
			if(smallest > b[i])
			{
				secsmallest=smallest;
				smallest=a[i];
			}
			else if(smallest > b[i] || smallest==secsmallest)
			{
				if(smallest!=b[i])
					secsmallest=b[i];
			}
		}
		
		
		System.out.println(secsmallest);
		
		
		
		
	}
	}




















