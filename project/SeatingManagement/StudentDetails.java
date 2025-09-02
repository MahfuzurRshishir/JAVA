import java.lang.*;
public class StudentDetails implements Admin
{
	
	private String id;
	private String name;
	private String department;
	public  StudentDetails ()
	{
		
	}
			
	public StudentDetails(String name,String id,String department)
	{
		
		
		this.id=id;
		this.name=name;
		this.department=department;
	}	
	public void setId(String id)
	{
		this.id=id;
	}
	public String getId()
	{
		return id;
	}
	public void setName(String name)
	{
		this.name=name; 
	}
	public String getName()
	{
		return name;
	}
	public void setDepartment(String department)
	{
		this.department=department;
	}
	public String getDepartment()
	{
		return department;
	}
	 public  void showDetails()
	{
                System.out.println("details of student");
		System.out.println("Student Name is:"+name);
		System.out.println("Student Id is:"+id);
		System.out.println("Student Department is:"+department);
                System.out.println();
			
	}
}