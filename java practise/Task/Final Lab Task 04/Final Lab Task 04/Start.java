import java.lang.*;
public class Start
{
	public static void main(String args[])
	{
		ScientificCalculator sc=new ScientificCalculator(5,6);
		
		System.out.println("DETAILS FOR BASIC CALCULATOR");
		System.out.println("----------------------------");
		System.out.println("Sum of the given numbers :"+sc.add());
		System.out.println("Abstraction of the given numbers :"+sc.substract());
		System.out.println("Multiplication of the given numbers:"+sc.multiply());
		System.out.println("Division of the given numbers :"+sc.divide());
		System.out.println();
		System.out.println("DETAILS FOR SCIENTIFIC CALCULATOR");
		System.out.println("---------------------------------");
		System.out.println("Power value of given numbers :"+sc.toThePow());
		
		
		
	}
}
		