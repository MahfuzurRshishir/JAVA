import java.lang.*;
public class AllocationDetails
{
	private  String buildingName;
	private String floorNumber;
	private int roomNumber;
	private  int coloumNumber;
	private int rowNumber;
	
	 public AllocateStudent ()
	 {
		 
	 }
	 public AllocateStudent(String buildingName,String floorNumber,String roomNumber,int coloumNumber,int rowNumber )
	 {
	    this.buildingname=buildingName;
        this.floorNumber=floorNumber;
        this.roomNumber=roomNumber;
		this.coloumNumber=coloumNumber;
		this.rowNumber=rowNumber;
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
    public void setRoomNumber(int roomNumber)
    {
        this.roomNumber=roomNumber;
    }
    public int getRoomNumber()
    {
        return roomNumber;
    }
	public void setColoumNumber(int coloumNumber)
	{
		this.coloumNumber=coloumNumber;
	}
	public int getColoumNumber()
	{
		return coloumNumber;
	}
		
	 public void setRowNumber(int rowNumber)
	{
		this.rowNumber=rowNumber;
	}
	public int getRowNumber()
	{
		return rowNumber;
	}
	
	public void showAllocateStudent()
	 {
        
        System.out.println("Building Name is:"+buildingName);
        System.out.println("Floor Number is:"+floorNumber);
        System.out.println("Room Number is:"+roomNumber);
		System.out.println("Coloum Number is:"+coloumNumber);
		System.out.println("Row Number is:"+rowNumber);
            
    }
	
	
}	