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
	  double a=value1+value2;
	  System.out.println("add of the two number:"+a);
	  System.out.println();
  }
  public double substract()
  {
	  double s=value1-value2;
	  System.out.println("Substract of the two number:"+s);
	  System.out.println();
  }
  public double multiply()
  {
	  double m=value1*value2;
	  System.out.println("multiply of the two number:"+m);
	  System.out.println();
  }
  public double divide()
  {
	  double d;
	  if(value2!=0)
	  {
         d=value1/value2;
	     System.out.println("divide of the two number:"+d);
	     System.out.println();
	  }
	  else
	  {
		  System.out.println("Can not divide any number by 0"); 
	  }
  } 
}