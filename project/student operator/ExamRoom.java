package Class;

public class ExamRoom
 {
    private int roomNumber;
	private String buildingName;
    private int floorNumber;
	private int columnNumber;
	private int rowNumber;
	private boolean isCapacity;//false mean no one in this ExamRoom 
                           //true mean some one in this ExamRoom
	//default constructor
    public ExamRoom()
    {
        this.capacity=0.00;
    }
	//perameteraised constructor
     public ExamRoom(int roomNumber,String buildingName,int floorNumber,int columnNumber, int rowNumber,boolean isCapacity)
    
    {
        this.roomNumber=roomNumber;
        this.buildingName=buildingName;
        this.floorNumber=floorNumber;
        this.columnNumber=columnNumber;
        this.rowNumber=rowNumber;
        this.isCapacity=isCapacity;
        
    }
	//setter method
   
    public void setIsCapacity(boolean isCapacity)
    {
        this.isCapacity=isCapacity;
    }
    public void setRoomNumber(int roomNumber) {
        this.roomNumber=roomNumber;;
    }
    public void setBuildingName(String buildingName) {
        this.buildingName=buildingName;
    }
    public void setFloorNumber(int floorNumber) {
        this.floorNumber=floorNumber;
    }
    public void setColumnNumber(int columnNumber) {
        this.columnNumber=columnNumber;
    }
    public void setRowNumber(int rowNumber) {
        this.rowNumber=rowNumber;
    }
	//getter method
    
    public boolean getIsCapacity()
    {
        return isCapacity;
    }
    public int getRoomNumber()
	{
        return roomNumber;
    }
    public String getBuildingName()
	{
        return buildingName;
    }
    public int getFloorNumber()
	{
        return floorNumber;
    }
    public int getColumnNumber()
	{
        return columnNumber;
    }
    public int getRowNumber() 
	{
        return rowNumber;
    }
    

    public void showInfo()
    {
        System.out.println("------Exam Room Details------");
        System.out.println("Room Number is:"+getRoomNumber());
        System.out.println("Building Name is:"+getBuildingName());
        System.out.println("Floor Number is:"+getFloorNumber());
        System.out.println("Column Number is"+getColumnNumber());
		System.out.println("Row Number is"+getRowNumber());
        System.out.println("------------------------");
    }
}
