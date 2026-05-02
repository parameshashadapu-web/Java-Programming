package mockpart2;
public class parent {
String name;
int age;
double salary;
parent(String name,int age ,double salary){
  this.name=name;
  this.age=age;
  this.salary=salary;
  
}
public void display() {
	System.out.println("Name:"+name);
	System.out.println("age"+age);
	System.out.println("salary"+salary);
	
}

}
