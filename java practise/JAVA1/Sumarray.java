import java.lang.*;
public class Sumarray
{
public static void main(String args[])
{
int A[]=new int [5];
A[0] = 50;
A[1] = 20;
A[2] = 90;
A[3] = 40;
A[4] = 10;


double sum =0;
for(int i=0;i<5;i++)
{
	sum=sum+A[i];
}
System.out.println("summition is:"+sum);
}
	
}