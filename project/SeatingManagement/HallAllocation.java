    import java.lang.*;
    public class HallAllocation implements Admin
	{
	private String buildingName;
	private String floorNumber;
	private String roomNumber;
	public  HallAllocation()
	{
		
	}
			
	public HallAllocation(String buildingName,String floorNumber,String roomNumber)
	{
			
		this.buildingName=buildingName;
		this.floorNumber=floorNumber;
		this.roomNumber=roomNumber;
		
	}	
	
	public void setBuildingName(String buildingName)
	{
		this.buildingName=buildingName; 
	}
	public String getBuildingName()
	{
		return buildingName;
	}
	public void setfloorNumber(String floorNumber)
	{
		this.floorNumber=floorNumber;
	}
	public String getFloorNumber()
	{
		return floorNumber;
	}
	public void setRoomNumber(String roomNumber)
	{
		this.roomNumber=roomNumber;
	}
	public String getRoomNumber()
	{
		return roomNumber;
	}
	 public  void showDetails()
	{
		System.out.println("details of hall allocation");
		System.out.println("Building Name is:"+buildingName);
		System.out.println("Floor Number is:"+floorNumber);
		System.out.println("Room Number is:"+roomNumber);
                System.out.println();
			
	}
}