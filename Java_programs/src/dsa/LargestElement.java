package dsa;

public class LargestElement {
public static void main(String[] args) {
	int arr[]= {1,2,34,4,54,55,55};
	int largest=Integer.MIN_VALUE;
	int secondlargest=Integer.MIN_VALUE;
	for (int i = 0; i < arr.length; i++) {
		
		if(largest<arr[i])
		{
			secondlargest=largest;
			largest=arr[i];
			
		}
		else if(arr[i]<largest && arr[i]>secondlargest)
		{
			secondlargest=arr[i];
		}
	
	}
	System.out.println(largest);
	System.out.println(secondlargest);
}
}
