package javapart3;

import java.util.LinkedHashMap;
import java.util.Scanner;

class Employee{
	String name;
	int id;
	double salary;
	
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}


	public Employee(String name, int id, double salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	
	
	
}
public class Emp {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Employee e1= new Employee("Allen", 101, 5000);
		Employee e2= new Employee("King", 102, 6000);
		Employee e3= new Employee("Smith", 103, 7000);
		Employee e4= new Employee("Steve", 104, 8000);
		
		LinkedHashMap<Integer, Employee> l=new LinkedHashMap<Integer, Employee>();
		l.put(101, e1);
		l.put(102, e2);
		l.put(103, e3);
		l.put(104, e4);
		System.out.println("enter id");
		int id=sc.nextInt();
		if(l.containsKey(id))
			System.err.println(l.get(id));
		
	}

}
