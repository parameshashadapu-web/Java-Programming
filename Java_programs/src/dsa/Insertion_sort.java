package dsa;
import java.util.Arrays;
public class Insertion_sort {
	public static void main(String[] args) {
		int arr[]= {3,46,64,12,82,43};
		for(int i=1;i<arr.length;i++)
		{
			int key=arr[i];
			int j=i-1;
			while(j>-1 && arr[j]>key)
			{
				arr[j+1]=arr[j];
						j--;
			}
			arr[j+1]=key;
			
		}
	
		System.out.println(Arrays.toString(arr));
	}
}
