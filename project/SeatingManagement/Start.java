import java.lang.*;
public class Start
{
	public static void main (String args[])
	{
		StudentDetails sd=new StudentDetails ();
		sd.showDetails();
		
		ExamScheduling es=new ExamScheduling ();
		es.showDetails();
		
		HallAllocation ha=new HallAllocation (" );
		ha.showDetails();
		
		SubjectDetails sjd=new SubjectDetails ("java","phgj-7","Ahona");
		sjd.showDetails();
		
		HallDetails hd=new HallDetails("1-6","2-6");
		hd.showDetails();
		
		DepartmentsAndCourses dac=new DepartmentsAndCourses ("CSE","Java");
		dac.showDetails();
          
                AllocateProctor ap=new AllocateProctor();
                ap.showDetails();
		
		
		
		
		
		
	}
}