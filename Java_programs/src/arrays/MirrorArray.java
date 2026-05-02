package arrays;

public class MirrorArray {

	public static void main(String[] args) {
		int arr[]= {1,2,3,3,2,1};
		int first[]=new int[arr.length/2];
		int l=arr.length-first.length;
		int second[]=new int[l];
		int i=0; int k=0;
		for(i=0;i<first.length;i++) {
			first[i]=arr[i];
			System.out.println(first[i]);
		}

		System.out.println("i="+i);
		for(int j=arr.length-1;j>l;j--) {
			
			second[k]=arr[i];
			k++;
			System.out.println(second[k]);
//			System.out.println(second[k]);
		}
		
	}

}
