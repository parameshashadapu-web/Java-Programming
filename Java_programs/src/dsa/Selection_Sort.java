package dsa;

import java.util.Arrays;

public class Selection_Sort 
{
  public static void main(String[] args) 
  {
	int arr[]= {5,8,6,4,9,3,7};
	for(int i=0;i<arr.length;i++)
	{
		int index=i;
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[index]>arr[j]) index=j;
		}
		if(i!=index)
		{
			int temp=arr[i];
			arr[i]=arr[index];
			arr[index]=temp;
		}
	}
	System.out.println(Arrays.toString(arr));
  }
}
