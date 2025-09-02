import java.lang.*;
public class Account
{
	private String accountName;
	private double balance;
	private int accountNumber;
	 
	
	 public Account ()
	 {
		 
	 }
	 public Account(String accountName,double balance,int accountNumbers)
	 {
		this.accountName=accountName;
		this.balance=balance;
		this.accountNumber=accountNumber;
	 }
	
		
	 public void setAccountName(String accountName)
	{
		this.accountName=accountName;
	}
	public String getAccountName()
	{
		return accountName;
	}
	
	public void setBalance(double balance)
	{
		this.balance=balance;
	}
	public double getBalance()
	{
		return balance;
	}
	
	public void setAccountNumber(int accountNumber)
	{
		this.accountNumber=accountNumber;
	}
	public int getaccountNumber()
	{
		return accountNumber;
	}
	public void deposit(double amount)
	 {
		balance=balance+amount;
		System.out.println("This deposit balance is:"+balance);
		
	 }
	 public void withdraw(double amount)
	 {
		balance=balance-amount;
		System.out.println("This withdraw balance is:"+balance);
		
	 }
	 public void showProductInfo(Account a)
	 {
		
		System.out.println("This account name is:"+accountName);
		System.out.println("This balance is:"+balance);
		System.out.println("This account Number is:"+accountNumber);
	 }
}	