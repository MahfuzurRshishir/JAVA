public class Start
{
	public static void main(String args[])
	{
	   BookShop bs1=new BookShop("Book Bichitra");
     
       Book b0=new Book("Bgcd","C++","Fariha",399.0,40);
       Book b1=new Book("Bnkn","Englisgh writting","Nowshin",500.0,50);
       Book b2=new Book("Fdcv","java","Shishir",600.0,60);
	   Book b3=new Book("Tnct","Math culculas","Mahfuj",400.0,70);
	   Book b4=new Book("Ascd","Bangladesh study","Monisha",300.0,80);
	   Book b5=new Book("Mncg","Database","Samiha",800.0,100);
	   Book b6=new Book("Jnct","Data solution","Rafid",200.0,20);
	   Book b7=new Book("Kcts","Islam","Akib",570.0,45);
	   Book b8=new Book("Gncb","History","Sadia",860.0,35);
	   Book b9=new Book("Tbht","Bangla","Sadit",280,77);
	   
	   
	   Book b[]=new Book[10];
		b[0]=b0;
		b[1]=b1;
		b[2]=b2;
		b[3]=b3;
		b[4]=b4;
		b[5]=b5;
		b[6]=b6;
		b[7]=b7;
		b[8]=b8;
		b[9]=b9;
		
	     
		b1.addQuantity(100);
		b1.sellQuantity(50);
		
		bs1.setBook(b);
      
        System.out.println("        -----------        ");
		System.out.println("Book name is : "+bs1.getName());
		System.out.println("        -----------        ");
		bs1.getBook();
		
		System.out.println();	  
	   
	}
    
		
}