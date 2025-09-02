
import java.lang.*;
public class AllocateProctor extends AllocationDetails implements Admin
{
	
	 
	public  void showDetails()
	{
           
           System.out.println("proctor allocation");
           System.out.println("Building Name is:"+buildingName);
           System.out.println("Floor Number is:"+floorNumber);
           System.out.println("Room Number is:"+roomNumber);
           System.out.println("proctor allocated with above information");
	}
}	