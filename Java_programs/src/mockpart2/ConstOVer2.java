package mockpart2;
 class ConstOVer2 {
String brand;
String color;
double price;

ConstOVer2(String brand,double price){
	this.brand=brand;
	this.price=price;

}

ConstOVer2(String brand,double price,String color){
	this.brand=brand;
	this.price=price;
    this.color=color;
}

public void display() {
	if(price!=0.0)
		System.out.println("Price:"+price);
	if(color!=null)
		System.out.println("Color:"+color);
	if(brand!=null)
		System.out.println("brand:"+brand);
	System.out.println("-------------------");
}
public static void main(String[] args) {
	ConstOVer2 c=new ConstOVer2("HP",70000.00);
	c.display();
	ConstOVer2 c1=new ConstOVer2("Dell",65000,"black");
	c1.display();
}
}
 

 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
