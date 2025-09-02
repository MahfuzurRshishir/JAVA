public class Start
{
	public static void main (String[]args)
	{
		Bookshop b1=new Bookshop ("BookStore");
		
		TextBook tb1= new TextBook("1st Release","James Harden","Tony Zaret",300,20,8);
		TextBook tb2= new TextBook("2nd Release","James Harden","Tony Zaret",300,20,8);
		TextBook tb3= new TextBook("3rd Release","James Harden","Tony Zaret",300,20,8);
		TextBook tb4= new TextBook("4th Release","James Harden","Tony Zaret",300,20,8);
		TextBook tb5= new TextBook("5th Release","James Harden","Tony Zaret",300,20,8);
		if(b1.insertTextBook(tb1))
		{
			System.out.println("TextBOOK 1 inserted");
		}
		else
		{
			System.out.println("TextBOOKs overflow");
		}
		b1.insertTextBook(tb2);
		b1.insertTextBook(tb3);
		b1.insertTextBook(tb4);
		b1.insertTextBook(tb5);
		
		
		StoryBook sb1= new StoryBook("First","Harly and davidson","swat",300,10,"Triller");
		StoryBook sb2= new StoryBook("Secound","Harry Potter","J.k Rawlin",500,20,"Adventure,Mystry");
		StoryBook sb3= new StoryBook("Third"," Anna Karenina","Leo Tolstoy",700,30,"Adventure");
		StoryBook sb4= new StoryBook("Forth","War and Peace","Leo Tolstoy",900,50,"Adventure");
		StoryBook sb5= new StoryBook("Fifth","The Adventures of Huckleberry Finn ","Mark Twain",1000,50,"Adventure");
		b1.insertStoryBook(sb1);
		b1.insertStoryBook(sb2);
		b1.insertStoryBook(sb3);
		b1.insertStoryBook(sb4);
		b1.insertStoryBook(sb5);
		b1.showAllTextBooks();
		b1.showAllStoryBooks();
		System.out.println("\nAfter Removing Story Book 3\n");
		if(b1.removeStoryBook(sb3))
		{
			System.out.println("Removed");
		}
		else
		{
			System.out.println("No match found");
		}
		b1.showAllStoryBooks();
		System.out.println("\nSearching Text Book 2\n");
		b1.searchTextBook("2nd Release").showDetails();
	}
}
