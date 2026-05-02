package mockpart2;
public class Person {
String name;
int age;
Mobile m;	
Person(String name,int age, int charge,String appname){
	this.name=name;
	this.age=age;
	m=new Mobile(charge, appname);
}
}
