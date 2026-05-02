package mockpart2;

import java.util.Scanner;

public class FactoryDriver {
public static void main(String[] args) {
}
public static FacoryMeth create()
{
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the brand");
   String brand=sc.next();
   System.out.println("enter the price");
   int price=sc.nextInt();
    return new FacoryMeth(brand,price);
	}
}
