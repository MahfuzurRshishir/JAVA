import java.lang.*;
public class Circle implements Shape
{
	private double radius;
   
 public Circle()
  {
	 this.radius=radius;	
  }
 public Circle (double radius)
 {
	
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
	  double area=3.14*radius*radius;
      System.out.println("Circle area is:" +area);
  }
  
}