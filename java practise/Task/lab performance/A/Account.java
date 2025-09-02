import java.lang.*;
public class Account
{
	private String accountName;
	private String accountNumber;
	public double balance;
	 
	
	 public Account ()
	 {
		 
	 }
	 public Account(String ana,String ano,double ba)
	 {
		 accountName=ana;
		 accountNumber=ano;
		 balance=ba;
		 
	 }
	 
	 public void setName(String ana)
	{
		accountName=ana;
	}
	public String getAccountName()
	{
		return accountName;
	}
	
	public void setAccountNumber(String ano)
	{
		accountNumber=ano;
	}
	public String getAccountNumber()
	{
		return accountNumber;
	}
	 
	public void setBalance(double ba)
	{
		balance=ba;
	}
	public double getBalance()
	{
		return balance;
	}
	void showDetails()
	{
		System.out.println("Account Name is:"+accountName);
		System.out.println("Account Number is:"+accountNumber);
		System.out.println("Balance is:"+balance);
	}
	
}	