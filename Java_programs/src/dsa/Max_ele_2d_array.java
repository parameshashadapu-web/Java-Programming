package dsa;

import java.util.Iterator;

public class Max_ele_2d_array 
{
public static void main(String[] args) {
	int arr[][]= {{1,2,3},{4,5,6},{7,9,8}};
	
	int res[]=new int[arr.length];
	for(int i=0;i<arr.length;i++)
	{
		int max=arr[i][0];
		for(int j=0;j<arr[i].length;j++)
		{
			if(arr[i][j]>max)
				max=arr[i][j];
		}
		res[i]=max;
	}
	for(int i=0;i<arr.length;i++)
	{
		System.out.println(res[i]);
	}
}
}
