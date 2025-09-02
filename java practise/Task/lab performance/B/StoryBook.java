import java.lang.*;
public class StoryBook
{
	private String isbn;
	private String bookTitle;
	private String authorName;
	private double price;
	private int availableQuantity;
	private String category;
	private static double discountRate;
	 
	
	 public StoryBook()
	 {
		 
	 }
	 public StoryBook(String isbn,String bookTitle,String authorName,double price,int availableQuantity,String category)
	 {
		 this.isbn=isbn;
		 this.bookTitle=bookTitle;
		 this.authorName=authorName;
		 this.price=price;
		 this.availableQuantity=availableQuantity;
		 this.category=category;
		 
	 }
	 
	 public void setIsbn(String isbn)
	{
		this.isbn=isbn;
	}
	public String getIsbn()
	{
		return isbn;
	}
	
	public void setBookTitle(String bookTitle)
	{
		this.bookTitle=bookTitle;
	}
	public String getBookTitle()
	{
		return bookTitle;
	}
	
	public void setAuthorName(String authorName)
	{
		this.authorName=authorName;
	}
	public String getAuthorName()
	{
		return authorName;
	}
	
	 
	public void setPrice(double price)
	{
		this.price=price;
	}
	public double getPrice()
	{
		return price=(price*discountRate/100);
	}
	
	public void setAvailableQuantity(int availableQuantity)
	{
		this.availableQuantity=availableQuantity
	}
	public int getAvailableQuantity()
	{
		return availableQuantity;
	}
	
	public void setCategory(String category)
	{
		this.category=category;
	}
	public String getPrice()
	{
		return category;
	}
	public void addQuantity(int amount)
	{
		availableQuantity=availableQuantity+amount;
	}
	
	public void sellQuantity(int amount)
	{
		availableQuantity=availableQuantity-amount;
	}
	void showDetails()
	{
		System.out.println("Isbn is:"+isbn);
		System.out.println("Book Title is:"+bookTitle);
		System.out.println("Author Name is:"+authorName);
		System.out.println("Price is:"+price);
		System.out.println("Available Quantity is:"+availableQuantity);
		System.out.println("category is:"+category);
	}
	
}	