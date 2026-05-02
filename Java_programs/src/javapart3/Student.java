package javapart3;
public class Student implements Comparable 
{
	String name;
	int sid;
	public Student(String name,int sid)
	{
		this.name=name;
		this.sid=sid;
	}
	public String toString()
	{
		return "["+"this.name"+name+"this.sid"+sid+"]";
		
	}
	@Override
	public  int compareTo(Object o) {
		Student s=(Student)	o;
		if(this.sid>s.sid) return +1;
		if(this.sid<s.sid) return -1;
		return 0;
	}
}
