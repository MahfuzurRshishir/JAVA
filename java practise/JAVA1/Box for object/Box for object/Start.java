import java.lang.*;
public class Start
{
	public static void main(String args[])
	{
		Box Boxes[]=new Box[10];
		
		Box b1=new Box();
		b1.setLength(1);
		b1.setWidth(2);
		b1.setHeight(3);
		
		Box b2=new Box();
		b2.setLength(4);
		b2.setWidth(5);
		b2.setHeight(6);
		
		Box b3=new Box();
		b3.setLength(7);
		b3.setWidth(8);
		b3.setHeight(9);
		
		Boxes[0]=b1;
		Boxes[5]=b2;
		Boxes[9]=b3;
		
		for(int i=0; i<Boxes.length; i++)
		{
			if(Boxes[i] !=null)
			{
			System.out.println("Boxes["+i+"] :Length :"+Boxes[i].getLength());
			System.out.println("Boxes["+i+"] :Width  :"+Boxes[i].getWidth());
			System.out.println("Boxes["+i+"] :Height :"+Boxes[i].getHeight());
			}
			else
			{
				System.out.println("There is no object for Boxes["+i+"]");
			}
		}
	}
}