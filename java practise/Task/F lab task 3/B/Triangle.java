import java.lang.*;
public class Triangle implements  Shape
{
	private double base;
    private double height;

 public Triangle()
  {
	
  }
 public Triangle (double base,double height)
 {
	 this.height=height;
	 this.base=base;
  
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
	  double area=0.5*height*base;
      System.out.println("Triangle area is:" +area);
  }
  
}