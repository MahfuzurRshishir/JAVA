import java.lang.*;
public class Start
{
	public static void main(String args[])
	{
		Student s1=new Student("Fariha","11-21657",3.00);
		Course c1=new Course("Database","999");
		s1.setCourse(c1);
		Student s2=new Student("Samiha","11-12065",4.00);
		s2.setCourse(c1);
		s1.showDetails();
		s2.showDetails();
	}
}