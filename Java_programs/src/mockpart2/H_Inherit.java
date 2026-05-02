package mockpart2;
class Inst{
	String name;
	String loc;
	Inst(String name, String loc){
		this.name=name;
		this.loc=loc;
	}
	void display() {
		System.out.println(name);
		System.err.println(loc);
	}
}

//parent class
class courses extends Inst{
	String coursename;
	String duration;
	courses(String coursename,String duration,String name,String loc ){
		super(name,loc);
		this.coursename=coursename;
		this.duration=duration; 
		
	}
	void dis() {
		System.out.println(coursename);
		System.out.println(duration);
	}
}

//child class
class Java extends Inst{
	String coursedet;
	int price;
	
	Java(String coursedet,int price,String name,String loc){
		super(name,loc);
		this.coursedet=coursedet;
		this.price=price;
	}
	
	void disply() {
		System.err.println(price);
		System.err.println(coursedet);
	}
}

//driver class
public class H_Inherit{
	public static void main(String[] args) {
		Java j=new Java("java fs", 24000, "qspiders", "hyd");
		j.disply();
		System.out.println(j.loc);
		System.out.println(j.name);
		System.out.println(j.coursedet);
	}

}
