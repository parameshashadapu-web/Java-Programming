package corejava;
public class StudentTS implements Comparable<StudentTS> {
	String name;
	int sid;
	double cgpa;
	
	StudentTS(String name,int sid,double cgpa)
	{
		this.name=name;
		this.sid=sid;
		this.cgpa=cgpa;
	}
	
	@Override
	public String toString() {
		return "Name:"+name+"\nsSID:"+sid+"/nCGPA:"+cgpa+"/n";
	}
	
	
//	//integer
//	@Override
//	public int compareTo1(StudentTS o) {
//		if(this.sid>o.sid)
//			return +1;
//		else if(this.sid<o.sid)
//			return -1;
//		else
//			return 0;
//	}
	
	
	//double
//	@Override
//	public int compareTo(StudentTS o) {
//		if(this.cgpa>o.cgpa)
//			return +1;
//		else if(this.cgpa<o.cgpa)
//			return -1;
//		else
//			return 0;
//		
//	}
	@Override
	public int compareTo(StudentTS o) {
		return this.name.compareTo(o.name);
	}
	
}