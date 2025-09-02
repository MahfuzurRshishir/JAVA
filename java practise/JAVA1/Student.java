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
	public void SetName(String n)
	{
		name=n;
	}
	public String getName()
	{
		return name;
	}