import java.lang.*;
import java.lang.Math;
public class ScientificCalculator extends BasicCalculator implements ScientificCalculation 
{
	public ScientificCalculator()
	{
		
	}
	public ScientificCalculator(double v1,double v2)
	{
		value1=v1;
		value2=v2;
	}
	
	public double toThePow()
	{
		double power=Math.pow(value1,value2);
	    return power;
	}
}