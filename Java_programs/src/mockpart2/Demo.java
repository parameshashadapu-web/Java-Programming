package mockpart2;

public class Demo {
static int a=10;
int b=20;
Demo(){
	a=a+5;
	b=a+5;
	}
void display() {
	System.out.println("nsm");
	System.out.println(a);
	System.out.println(b);
}
public static void main(String[] args) {
	

	// TODO Auto-generated method stub
	Demo d1=new Demo();
	d1.display();
	Demo d2=new Demo();
	d2.display();

}
}
