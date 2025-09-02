import java.lang.*;
public class Start 
{
	public static void main(String args[])
	{
		ScientificCalculator s1=new ScientificCalculator (88,99);
		s1.add();
		s1.substract();
		s1.multiply();
		s1.divide();
		System.out.println();
		s1.toThepow();
	}
}