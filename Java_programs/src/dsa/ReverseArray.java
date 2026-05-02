package dsa;

public class ReverseArray {

	public static void main(String[] args) {
		String p="Paramesh";
		String s="";
		for(int i=p.length()-1;i>=0;i--) {
			s=s+p.charAt(i);
		}
System.err.println(s);
	}

}
