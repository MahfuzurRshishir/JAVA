import java.lang.*;
public class BasicCalculator implements Calculation
{
	public double value1;
	public double value2;
	
	public BasicCalculator()
	{
		
	}
	public BasicCalculator(double v1,double v2)
	{
		value1=v1;
		value2=v2;
	}
	public void setValue1(double v1)
	{
		value1=v1;
	}
	public void setValue2(double v2)
	{
		value2=v2;
	}
	public double getValue1()
	{
		return value1;
	}
	public double getValue2()
	{
		return value2;
	}
	public double add()
	{
		double addiction=value1+value2;
		return addiction;
	}
	public double substract()
	{
		double substraction=value1-value2;
	    return substraction;
	}
	public double multiply()
	{
		double multiplication=value1*value2;
		return multiplication;
	}
	public double divide()
	{
		double division;
		division=value1/value2;
			return division;
	}
}