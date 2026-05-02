package dsa;

public class LaptopBattery {

	public static void main(String[] args) {
		int count=0;
		int battery=2; 
		int arr[]= {1,2,3,4,5};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>battery) {
				count++;
			}
		}
 System.out.println(count);
	}

}
