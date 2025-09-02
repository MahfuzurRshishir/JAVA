import java.lang.*;
public class Student
{
	private String id;
	private String name;
	private double cgpa;
	 
	
	 public Student ()
	 {
		 
	 }
	 public Student(String i,String n,double cg)
	 {
		 id=i;
		 name=n;
		 cgpa=cg;
	 }
	 public void display ()
	 {
		 
		 System.out.println("Id is:"+id);
		 System.out.println("Name is:"+name);
		 System.out.println("Cgpa is:"+cgpa);
	 }
	 public static void main(String args[])
	 {
		 Student s1=new Student ("22","Nowshin Fariha",9.9);
		 s1.display();
		 Student s2=new Student ("33","Nowshin Fariha",8.9);
		 s2.display();
	 }
}