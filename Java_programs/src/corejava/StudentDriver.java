package corejava;
import java.util.TreeSet;
public class StudentDriver {
public static void main(String[] args) {
    StudentTS s1=new StudentTS("dshsdd",101,6.868);
    StudentTS s2=new StudentTS("rfhd",105,7.868);
    StudentTS s3=new StudentTS("frhrsdd",107,6.0868);
    StudentTS s4=new StudentTS("dgfejhdd",109,8.868);
    StudentTS s5=new StudentTS("agvdvdd",102,8.968);
    
    TreeSet<StudentTS> t=new TreeSet<StudentTS>();
    t.add(s1);
    t.add(s2);
    t.add(s3);
    t.add(s4);
    t.add(s5);
    for(StudentTS ele:t) {
    	System.out.println(ele);
    }
}
}
