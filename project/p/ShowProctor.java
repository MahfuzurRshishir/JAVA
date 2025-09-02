import java.lang.*;
public class ShowProctor extends Proctor implements Interface
{
	 
	public void viewProctorDetails()
	{
		System.out.println("ShowProctor");
		System.out.println("Proctor Name is:"+proctorName);
		System.out.println("Proctor Id is:"+proctorId);
		System.out.println();
	}
}	