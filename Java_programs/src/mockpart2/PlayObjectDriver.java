package mockpart2;
public class PlayObjectDriver {
public static void main(String[] args) {
	PlayObjects p1=new PlayObjects("a", 102, 7.8);
	PlayObjects p2=new PlayObjects("b", 105, 9.8);
	display(p1,p2);
}
public static void display(PlayObjects p1,PlayObjects p2) {
	if(p1.cgpa>p2.cgpa) {
		System.err.println("name:"+p1.name+"\nsid:"+p1.sid+"\ncgpa:"+p1.cgpa);
	}
	else
		System.err.println("name:"+p2.name+"\nsid:"+p2.sid+"\ncgpa:"+p2.cgpa);	
}
}
