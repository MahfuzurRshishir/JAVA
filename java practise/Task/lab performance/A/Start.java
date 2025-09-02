public class Start
{
	public static void main(String args[])
	{
		
		FixedAccount f1=new FixedAccount(20.0,"Nowshin","4545",20000);
		f1.showDetails();
		System.out.println("Interest Rate is:"+f1.getInterestRate());
		f1.setYear(2);
		System.out.println("year is:"+f1.getYear());
		f1.calculateInterestAmount();
	}	
		
		
}