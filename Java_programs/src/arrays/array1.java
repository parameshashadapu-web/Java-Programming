package arrays;

public class array1 {
	public static void main(String[] args) {
		//prime elements in an array
		
//		int a[]= {1,2,3,5,478,4};
//		
//		for (int i = 0; i < a.length; i++)
//		{   
//			int count=0;
//			for(int j=1;j<=a[i];j++)
//			{
//				if(a[i]%j==0) count++;
//			}
//			if(count==2)
//				System.out.println(a[i]);
//		}
		
		
		
		//odd elements into new arrau
//		int a[]= {1,3,5,6,34,66,9};
//		int b[]=new int[a.length];
//		for(int i=0;i<a.length;i++) {
//			if(a[i]%2!=0)
//				System.out.println(a[i]);
//		}
	
		
		
		
		//odd elements into a new array
//		int a[]= {1,2,3,4,5};
//	     int b[]=new int[a.length];
//	     int j=0;
//		for(int i=0;i<a.length;i++)
//		{
//	     	if(a[i]%2!=0)
//			 b[j++]=a[i];
//		}
//		for(int i=0;i<a.length;i++) {
//			System.out.println(b[i]);
//		}
		
		
		//left rotation of an array
//		int a[]= {1,2,3,4,5,6};
//		int input=2;
//		int j=0;
//		int res[]=new int[a.length];
//		for(int i=input;i<a.length;i++) {
//			res[j]=a[i];
//			j++;
//		}
//		for(int i=0;i<input;i++) {
//			res[j]=a[i];
//			j++;
//		}
//		for(int i=0;i<res.length;i++)
//		{
//			System.out.print(res[i]+" ");
//		}
		
		
		
		//right rotation
//		int a[]= {1,2,3,4,5,6};
//		int input=2;
//		int j=0;
//		int res[]=new int[a.length];
//		for(int i=a.length-input;i<a.length;i++) {
//			res[j]=a[i];
//			j++;
//		}
//		for(int i=0;i<a.length-input;i++) {
//			res[j]=a[i];
//			j++;
//		}
//		for(int i=0;i<res.length;i++)
//		{
//			System.out.print(res[i]+" ");
//		}
//		
		
		
		//  read array in reverse order
	/*	int a[]= {1,2,3,4,5,6};
		for(int i=a.length-1;i>=0;i--) {
			System.out.print(a[i]+" ");
		}
		
	*/	
		
		//arrange elements in revrse order
/*		int a[]= {1,2,3,4,5,6};
		int i=0;
		int j=a.length-1;
		while(i<j) {
			if(a[i]%2!=0 && a[j]%2!=0) {
		   int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;
		}
		}
		for(int k=0;k<a.length;k++) {
			System.out.print(a[k]+" ");
		}
		*/
		
		/*
		int a[]= {1,1,2,23,3544,458};
		int smallest=Integer.MAX_VALUE;
		int secsmall=Integer.MAX_VALUE;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<smallest)
			{
				
				secsmall=smallest;
				smallest=a[i];
			}
			else if(a[i]<secsmall && a[i]>smallest)
			    secsmall=a[i];	
		}
		
		
		if(secsmall==Integer.MAX_VALUE)
		System.out.println("n0");
		else
		System.out.println(secsmall);		
*/
		
		
		
		//largest and second largest element in an array
	/*	
		int a[]= {1,2,3,3,4,56,6,66};
		int max1=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max1)
			{
				max2=max1;
				max1=a[i];
			}
			else if(a[i]<max1 && a[i]>max2)
			{
				max2=a[i];
			}
		}
		
		System.out.println(max2);
		System.err.println(max1);
	*/	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
}