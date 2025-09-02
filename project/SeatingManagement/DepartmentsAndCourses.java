import java.lang.*;
public class DepartmentsAndCourses implements Admin
{
	
	private String departmentsName;
	private String coursesName;
	
	public DepartmentsAndCourses()
	{
			
		
	}
			
	public DepartmentsAndCourses(String departmentsName,String coursesName)
	{
		
		this.departmentsName=departmentsName;
		this.coursesName=coursesName;
		
		
	}	
	public void setDepartmentsName(String departmentsName )
	{
		this.departmentsName=departmentsName;
	}
	public String getDepartmentsName()
	{
		return departmentsName;
	}
	public void setCoursesName(String coursesName )
	{
		this.coursesName=coursesName;
	}
	public String getCoursesName()
	{
		return coursesName;
	}
	 public  void showDetails()
	{
                System.out.println("details of dept and course");
		System.out.println("Departments Name is:"+departmentsName);
		System.out.println("Courses Name is:"+coursesName);
                System.out.println();
					
	}
}