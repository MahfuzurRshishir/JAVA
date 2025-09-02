import java.lang.*;
public class Banker
{
	private String name1;
	private int id1;
	private double bal1;
	
	private String name2;
	private int id2;
	private int bal2;
	
	public Banker()
	{
		
	}
	public Banker (String n,int i,double b)
	{
		name1=n;
		id1=i;
		bal1=b;
	}
	public void showInfo()
	{
		System.out.println("Name1 is:"+name1);
		System.out.println("Id1 is:"+id1);
		System.out.println("Bal1 is:"+bal1);
	}
	public Banker(String nn,int ii,int bb)
	{
		name2=nn;
		id2=ii;
		bal2=bb;
	}
	public void displayInfo()
	{
		System.out.println("Name2 is:"+name2);
		System.out.println("Id2 is:"+id2);
		System.out.println("Bal2 is:"+bal2);
	}
	public static void main (String args[])
	{
		Banker b1=new Banker("Nowshin",22,9.9);
		b1.showInfo();
		
		Banker b2=new Banker("Fariha",23,99);
		b2.displayInfo();
	}
	
}