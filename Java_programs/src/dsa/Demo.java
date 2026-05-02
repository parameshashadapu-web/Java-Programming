package dsa;

public class Demo {
public static void main(String[] args) {
	int a[]= {1,1,2};
	int b[]= {1,2,2};

	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a.length-1-i;j++)
		{
			if(a[i]>a[i+1]) {
				int temp=a[i];
				a[i]=a[i+1];
				a[i+1]=temp;
			}
			if(b[i]>b[i+1])
			{
				int temp=b[i];
				b[i]=b[i+1];
				b[i+1]=temp;
			}
		}	
	}
	for(int i=0;i<a.length;i++) {
		System.out.println(a[i] +" "+b[i]);
	}
}
}

