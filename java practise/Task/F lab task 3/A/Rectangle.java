import java.lang.*;
public class Rectangle extends Shape
{
	private double lenght;
    private double width;

 public Rectangle()
  {
	
  }
 public Rectangle (double lenght,double width)
 {
	super(lenght,width);
 }	
 
  public void setLenght(double lenght)
  {
     this.lenght=lenght;	  
  }
  public double getLenght()
  {
	  return lenght;
  }  
  public void setWidth(double width)
  {
	  this.width=width;
  }
  
  public double getWidth()
  {
	  return width;
  }
  public void displayArea ()
  {
	  double area=dim1*dim2;
      System.out.println("Rectangle area is:" +area);
  }
  
}