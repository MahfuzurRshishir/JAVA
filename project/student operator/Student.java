package Class;

public class Student 
{
    
    private String sFullName,studentId,department,sEmail,sPassword,sUserName,courseName;

    public Student()
    {
       
    }

    //Perameteraised Constructor
    public Student(String sFullName,String studentId,String department,String sEmail,String sPassword,String sUserName,String courseName)
    {
        this.sFullName=sFullName;
		this.studentId=studentId;
		this.department=department;
		this.sEmail=sEmail;
		this.sPassword=sPassword;
		this.sUserName=sUserName;
		this.courseName=courseName;
        
    }

    //setter method
    public void setSFullName(String sFullName)
	{
        this.sFullName=sFullName;
    }
	public void setStudentId(String studentId)
	{
        this.studentId=studentId;
    }
	public void setDepartment(String department)
	{
        this.department=department;
    }
    public void setSEmail(String sEmail) 
	{
        this.sEmail=sEmail;
    }
    public void setSPassword(String sPassword)
	{
        this.sPassword=sPassword;
    }
    public void setSUserName(String sUserName)
	{
        this.sUserName=sUserName;
    }
	 public void setCourseName(String courseName)
	{
        this.courseName=courseName;
    }
	
    
    //getter method
    public String getSFullName() 
	{
        return sFullName;
    }
	public String getStudentId()
	{
        return studentId;
    }
	public String getDepartment()
	{
        return department;
    }
    public String getSEmail() 
	{
        return sEmail;
    }
    public String getSPassword()
	{
        return spassword;
    }
    public String getSUserName()
	{
        return sUserName;
    }
	public String getCourseName()
	{
        return courseName;
    }
	
}
