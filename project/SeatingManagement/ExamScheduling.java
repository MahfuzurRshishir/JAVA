import java.lang.*;
public class ExamScheduling implements Admin
{
	
	private String time;
	private String date;
	private String day;
	private String slot;
	public ExamScheduling ()
	{
			
		
	}
			
	public ExamScheduling(String time,String date,String day,String slot)
	{
		
			
		this.slot=slot;
		this.day=day;
		this.time=time;
		this.date=date;
			
		
	}	
	public void setTime(String time )
	{
		this.time=time;
	}
	public String getTime()
	{
		return time;
	}
	public void setDate(String date)
	{
		this.date=date; 
	}
	public String getDate()
	{
		return date;
	}
	public void setDay(String day)
	{
		this.day=day;
	}
	public String getDay()
	{
		return day;
	}
	public void setSlot(String slot)
	{
		this.slot=slot;
	}
	public String getSlot()
	{
		return slot;
	}
	 public  void showDetails()
	{
                System.out.println("details of exm schedule");
		System.out.println("Exam Slot is:"+slot);
		System.out.println("Exam Day is:"+day);
		System.out.println("Exam Date is:"+date);
		System.out.println("Exam Time is:"+time);
                System.out.println();
			
	}
}