import java.lang.*;
public class Student
{
	private String name;
	private String id;
	private double cgpa;
	private static int count=0;
	
	public Student()
	{
		count++;
	}
	public Student(String n,String i,double cg)
	{
		count ++;
		name=n;
		id=i;
		cgpa=cg;
	}
	public void display ()
	{
		
		System.out.println("Name is:"+name);
		System.out.println("Id is:"+id);
		System.out.println("Cgpa is:"+cg);
	}
	public static void main(String args[])
	{
		Student s1=new Student("Nowshin","111",9.99);
		s1.display();
		System.out.println("Total obj:"+Student.count);
		Student1 s1=new Student1("Fa");
		s2.display();
		System.out.println("Total obj:"Student.count);
	}
}
	