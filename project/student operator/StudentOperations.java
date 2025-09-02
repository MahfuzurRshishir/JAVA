package Class;

import interfaces.*;

public class StudentOperations implements StudentIF 
{
    private static Student[] students = new Student[40];
	
	
    //getter  and setter method
    public static void setStudents(Student[] students)
	{
        StudentOperations.students = students;
    }
    public static Student[] getStudents()
	{
        return students;
    }

    //save Student
    public static int save(Student s)
    {
        int flag=0;
        for(int i=0;i<students.length;i++)
        {
            if(students[i]==null)
            {
                students[i]=t;
                flag=1;
                break;
            }
        }
        return flag;
    }

    //checking user name and password
    public static boolean validate(String userName,String password)
    {
        Boolean flag = false;
        for(int i=0;i<students.length;i++)
        {
            if(students[i]!=null)
            {
                if(students[i].getUserName().equals(userName) && students[i].getPassword().equals(password))
                {
                    flag=true;
                    break;
                }
            }
        }
        return flag;
    }

    //manage a students
    public void manageStudents(Exam E)
    {
        s.setIsManage(true);
        System.out.println("Student Is manage For You");
    }
}