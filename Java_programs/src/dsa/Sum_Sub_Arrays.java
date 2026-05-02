package dsa;
public class Sum_Sub_Arrays {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5};
	int res=0;
	for(int i=0;i<arr.length;i++)
	{
		int sum=0;
		for(int j=i;j<arr.length;j++) {
			sum=sum+arr[j];
			res+=sum;
		}
	}
	System.out.println(res);
}
}
