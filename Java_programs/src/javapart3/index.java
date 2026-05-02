package javapart3;
import java.util.Arrays;
public class index 
{
	public static void main(String[] args)
	{
		String str1="raju";
		String str2="raja";
		System.out.println(str1.compareTo(str2));
		String arr[]= {"rahul","ravi","raja","ravi"};
		System.out.println(Arrays.toString(arr));
		Arrays.toString(arr);
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		char ch[]= {'a','d','b','z','c'};
		System.out.println(Arrays.toString(ch));
		Arrays.sort(ch);
		System.out.println(Arrays.toString(ch));
	}

}
