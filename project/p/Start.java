import java.lang.*;
public class Start 
{
	public static void main (String args[])
	{
		
		AddProctor ap=new AddProctor();
		ap.viewProctorDetails();
		
		RemoveProctor rp=new RemoveProctor();
		rp.viewProctorDetails();
		
		ShowProctor sp=new ShowProctor();
		sp.viewProctorDetails();
		
		UpgradeProctorDetails up=new UpgradeProctorDetails();
		up.viewProctorDetails();
		
		
	}
}