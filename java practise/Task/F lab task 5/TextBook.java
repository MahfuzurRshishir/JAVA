import java.lang.*;
public class TextBook extends Book
{
	private int Standard;
	
	
	public TextBook()
	{
		
	}
	public TextBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity,int standard)
	{
		super(isbn,bookTitle,authorName,price,availableQuantity);
		this.standard=standard;
	}
	
	public void setStandard(int standard)
	{
		this.standard=standard;
	}
	public int getStandard()
	{
		return standard;
	}
	public void showDetails()
	{
		System.out.println("Information about the TextBook");
		super.showDetails();
		System.out.println("Standard: "+this.standard);
	}
	
}