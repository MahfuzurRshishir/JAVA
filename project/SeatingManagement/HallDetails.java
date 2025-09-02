import java.lang.*;
public class HallDetails implements Admin
{
	private  String coloumNumber;
	private String rowNumber;
	 
	
	 public HallDetails ()
	 {
		 
	 }
	 public HallDetails(String coloumNumber,String rowNumber)
	 {
		 this.coloumNumber=coloumNumber;
		 this.rowNumber=rowNumber;
	 }
	 public void setColoumNumber(String coloumNumber)
	{
		this.coloumNumber=coloumNumber;
	}
	public String getColoumNumber()
	{
		return coloumNumber;
	}
		
	 public void setRowNumber(String rowNumber)
	{
		this.rowNumber=rowNumber;
	}
	public String getRowNumber()
	{
		return rowNumber;
	}
	 public  void showDetails()
	{
		System.out.println("Coloum Number is:"+coloumNumber);
		System.out.println("Row Number is:"+rowNumber);
	}
	
}	