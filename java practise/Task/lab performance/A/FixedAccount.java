public class FixedAccount extends Account
{
	private double interestRate;
	private int year;
	public FixedAccount()
	{
		
	}
	public FixedAccount(double ir,String ana,String ano,double ba)
	{
		super(ana,ano,ba);
	   interestRate=ir;
	}
	
	public void setInterestRate(double ir)
	{
		interestRate=ir;
	}
	public double getInterestRate()
	{
		return interestRate;
	}
	public void setYear(int y)
	{
		year=y;
	}
	public int getYear()
	{
		return year;
	}
	public void calculateInterestAmount()
	{
		double Amount=balance*year*interestRate;
		System.out.println("Total interest amount is:"+Amount);
	}
	
}