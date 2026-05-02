package javapart3;

import java.util.TreeSet;

class Students  implements Comparable<Students>{
	String name;
	int id;
	double cgpa;
	
	public Students(String name, int id, double cgpa) {
		super();
		this.name = name;
		this.id = id;
		this.cgpa = cgpa;
	}

	@Override
	public String toString() {
		return "Students [name=" + name + ", id=" + id + ", cgpa=" + cgpa + "]";
	}
	
/*	public int  compareTo(Student o) {
		if(this.cgpa>o.cgpa) {
			return 1;
		}
		else if(this.cgpa<o.cgpa){
			return -1;
		}
		else {
			return 0;
		}
		
	}*/
	
	@Override
	public int compareTo(Students o) {
		return this.name.compareTo(name);
	}
	
	
}
public class TreesetStudent {
	public static void main(String[] args) {
		TreeSet<Students> t=new TreeSet<Students>();
		Students s1=new Students("sai", 406, 68.8);
		Students s2=new Students("laxman", 436, 60.6);
		Students s3=new Students("rk", 420, 62.5);
		System.out.println("nfdjk");
		for(Students ele:t) {
		System.out.println(ele);
		}
	}

}
