import java.lang.*;
public class Circle extends Shape
{
	private double radius;
   
 public Circle()
  {
	
  }
 public Circle (double radius)
 {
	super(radius,radius);
 }	
 
  public void setRadius(double radius)
  {
     this.radius=radius;	  
  }
  public double getRadius()
  {
	  return radius;
  }  
  
  public void displayArea ()
  {
	  double area=3.14*dim1*dim1;
      System.out.println("Circle area is:" +area);
  }
  
}