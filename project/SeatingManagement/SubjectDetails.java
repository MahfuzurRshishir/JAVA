import java.lang.*;
public class SubjectDetails implements Admin
{
	private  String subjectName;
	private String section;
	private String facultyName;
	 
	
	 public SubjectDetails ()
	 {
		 
	 }
	 public SubjectDetails(String subjectName,String section,String facultyName)
	 {
		 this.subjectName=subjectName;
		 this.section=section;
		 this.facultyName=facultyName;
	 }
	 public void setSubjectName(String subjectName)
	{
		this.subjectName=subjectName;
	}
	public String getSubjectName()
	{
		return subjectName;
	}
		
	 public void setSection(String section)
	{
		this.section=section;
	}
	public String getSection()
	{
		return section;
	}
	
	public void setFacultytName(String facultyName)
	{
		this.facultyName=facultyName;
	}
	public String getFacultyName()
	{
		return facultyName;
	}
	
	 public  void showDetails()
	{
		System.out.println("Subject Name is:"+subjectName);
		System.out.println("Section is:"+section);
		System.out.println("Faculty Name is:"+facultyName);
	}
	
}	