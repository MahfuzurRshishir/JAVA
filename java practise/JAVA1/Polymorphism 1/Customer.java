import java.lang.*;
public class Customer
{
	private int nid;
	private String name;
	SavingsAccount sa;
	FixedAccount fa;
	
	public Customer()
	{
		
	}
	public Customer(int nid,String name,SavingsAccount sa,FixedAccount fa)
	{
		this.nid=nid;
		this.name=name;
		this.sa=sa;
		this.fa=fa;
	}
	public void setNid(int nid)
	{
		this.nid=nid;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setSavingsAccount(SavingsAccount sa)
	{
		this.sa=sa;
	}
	public void setFixedAccount(FixedAccount fa)
	{
		this.fa=fa;
	}
	public int getNid()
	{
		return nid;
	}
	public String getName()
	{
		return name;
	}
	public void getSavingsAccount()
	{
		System.out.println("Details for Savings Account");
		
		System.out.println("Account number :"+sa.getAccountNo());
		System.out.println("Balance is     :"+sa.getBalance());
		System.out.println("Interest rate  :"+sa.getInterestRate());
		System.out.println();
	}
	public void getFixedAccount()
	{
		System.out.println("Details for Fixed Account");
		
		System.out.println("Account number :"+fa.getAccountNo());
		System.out.println("Balance is     :"+fa.getBalance());
		System.out.println("Tenure Year    :"+fa.getTenureYear());
		System.out.println();
	}
	public void customerDetails()
	{
		System.out.println("Customer National Id:"+nid);
		System.out.println("Customer name       :"+name);
	}
}