import java.lang.*;
public class BookShop
{
	private String name;
	Book books[];
	
	public BookShop()
	{
		
	}
	public BookShop(String name)
	{
		this.name=name;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setBooks(Book b[])
	{
		books=b;
	}
	
	public Book getBook()
	{
        int count=books.length;
		for(int i=0;i<count;i++)
		{
		
		System.out.println("Isbn is: "+books[i].getIsbn());
		System.out.println("BookTitle is: "+ books[i].getBookTitle());
		System.out.println("Author Name is: "+books[i].getAuthorName());
		System.out.println("Price is: "+ books[i].getPrice());
		System.out.println("AvailableQuantity is: "+books[i].getAvailableQuantity());
		
		}
	}
	public void ShowBook()
	{
		System.out.println("Book Shop Name is : "+name);
	}
	
}