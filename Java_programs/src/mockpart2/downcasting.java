package mockpart2;
 class Parent{
	int a=10;
}

class Child extends Parent{
	int b=20;
}
class Child2 extends Parent{
	int c=30;
}
public class downcasting {
public static void main(String[] args) {
	Parent p1=new Child();
	Child c1=(Child)p1;
	System.out.println(c1.a);
	System.out.println(c1.b);
    System.out.println(p1.a);	
}
}

//upcating 
/* disadv:with the help of upcasting we can access only super class members only
 * we cannot acess subclass mem
 * */

//downcasting
/* disadv:when the object  doesnot have the properties of reference variables
 * then we will get class-cast-exception
 * we can overcome this by instanceOf operator
 * */










