package Recurrsion;

public class NatNumSum {
public static void main(String[] args) {
	int num=3;
	System.out.println(sumN(num));
	
}

public static int sumN(int num){
	if(num==1) return 1;
	if(num==0) return 1;
	return num*(sumN(num-1));
}

}
