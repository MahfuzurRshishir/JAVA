import java.lang.*;
public class Student
{
	
	private String name;
	private String id;
	private double cgpa;
	Course course;
	public Student()
	{
		
	}
	public Student(String name,String id,double cgpa)
	{
		this.name=name;
		this.id=id;
		this.cgpa=cgpa;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setId(String id)
	{
		this.id=id;
	}
	public void setCgpa(double cgpa)
	{
		this.cgpa=cgpa;
	}
	public void setCourse(Course course)
	{
		this.course=course;
	}
	
	public Course getCourse()
	{
		return course;
	}
	public String getName()
	{
		return name;
	}
	public String getId()
	{
		return id;
	}
	public double getCgpa()
	{
		return cgpa;
	}
	public void showDetails()
	{
		System.out.println("Name is : "+name);
		System.out.println("Id is : "+id);
		System.out.println("Cgpa is : "+cgpa);
		course.showDetails();
				
	}
}