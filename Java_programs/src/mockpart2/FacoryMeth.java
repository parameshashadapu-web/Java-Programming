package mockpart2;
public class FacoryMeth {
String name;
int price;
FacoryMeth(String name,int price){
	this.name=name;
	this.price=price;
}
public FacoryMeth() {
	// TODO Auto-generated constructor stub
}
public void display() {
	System.out.println("Brand"+name);
	System.out.println("Price"+price);
}
}
