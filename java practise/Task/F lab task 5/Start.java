public class Start
{
	public static void main(String args[])
	{
	   BookShop bs1=new BookShop("Book Bichitra");
     
       
	   TextBook tb1=new TextBook("Mncg","Database","Samiha",800.0,100,700);
	   TextBook tb2=new TextBook("Jnct","Data solution","Rafid",200.0,20,200);
	   TextBook tb3=new TextBook("Kcts","Islam","Akib",570.0,45,400);
	   TextBook tb4=new TextBook("Gncb","History","Sadia",860.0,35,900);
	   TextBook tb5=new TextBook("Tbht","Bangla","Sadit",280.0,77,500);
	   
	   if(bs1.insertTextBook(tb1))
		{
			System.out.println("TextBOOK 1 inserted");
		}
		else
		{
			System.out.println("TextBOOKs overflow");
		}
		bs1.insertTextBook(tb2);
		bs1.insertTextBook(tb3);
		bs1.insertTextBook(tb4);
		bs1.insertTextBook(tb5);
	   
	   
	   
	   StoryBook sb1=new StoryBook("Bgcd","C++","Fariha",399.0,40,"Nt book");
       StoryBook sb2=new StoryBook("Bnkn","Englisgh writting","Nowshin",500.0,50,"Bd book");
       StoryBook sb3=new StoryBook("Fdcv","java","Shishir",600.0,60,"Jp Book");
	   StoryBook sb4=new StoryBook("Tnct","Math culculas","Mahfuz",400.0,70,"Ms book");
	   StoryBook sb5=new StoryBook("Ascd","Bangladesh study","Monisha",300.0,80,"RU book");
	   
	   
	   
	    bs1.insertStoryBook(sb1);
		bs1.insertStoryBook(sb2);
		bs1.insertStoryBook(sb3);
		bs1.insertStoryBook(sb4);
		bs1.insertStoryBook(sb5);
		bs1.showAllTextBooks();
		bs1.showAllStoryBooks();
		System.out.println("\nAfter Removing Story Book 3\n");
		if(bs1.removeStoryBook(sb3))
		{
			System.out.println("Removed");
		}
		else
		{
			System.out.println("No match found");
		}
		bs1.showAllStoryBooks();
		System.out.println("\nSearching Text Book 2\n");
		bs1.searchTextBook("2nd Release").showDetails();
	}  
	   

    
}