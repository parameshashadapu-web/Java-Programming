package number_programs;

public class PrimeRetType {
public static void main(String[] args) {
	int num=10;
System.out.println(	prime(num));
}
public static boolean prime(int num){
	int count=0;
	for(int i=1;i<=num;i++) {
		if(num%i==0)
			count++;
	}
	return count==2;
	
}
}
