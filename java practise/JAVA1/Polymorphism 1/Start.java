import java.lang.*;
public class Start
{
	public static void main(String args[])
	{
		FixedAccount f1=new FixedAccount("542",50000,9);
		SavingsAccount s1=new SavingsAccount("400",90000,33);
		
		Customer c1=new Customer(87654,"Nowshin",s1,f1);
		c1.customerDetails();
		c1.getSavingsAccount();
		c1.getFixedAccount();
		
	}
}
