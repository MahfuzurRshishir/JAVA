import java.lang.*;
public class Triangle extends Shape
{
	private double base;
    private double height;

 public Triangle()
  {
	
  }
 public Triangle (double base,double height)
 {
	super(base,height);
 }	
 
  public void setHeight(double height)
  {
     this.height=height;	  
  }
  public double getHeight()
  {
	  return height;
  }  
  public void setBase(double base)
  {
	  this.base=base;
  }
  
  public double getBase()
  {
	  return base;
  }
  public void displayArea ()
  {
	  double area=0.5*dim1*dim2;
      System.out.println("Triangle area is:" +area);
  }
  
}