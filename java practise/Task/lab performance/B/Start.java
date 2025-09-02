public class Start
{
	public static void main(String args[])
	{
		
		Storybook s1=new Storybook("CNT","bangladesh document","Sisir gupta",1000.0,200,"cn");
		s1.setdiscountRate(20);
		System.out.println("Discount rate is:"+s1.getDiscountRate());
        System.out.println("Price is:"+s1.getPrice());
		s1.addQuantity(50);
		s1.sellQuantity(10);
		
		Textbook t1=new Textbook("MNT","bangladesh Identity","nasir gupta",1000.0,999,66);
		t1.setdiscountRate(20);
		System.out.println("Discount rate is:"+to1.getDiscountRate());
        System.out.println("Price is:"+t1.getPrice());
	}	t1.addQuantity(90);
		t1.sellQuantity(50);

    
		
}