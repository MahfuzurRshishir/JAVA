import java.lang.*;

public class ArrayDemo
{
	public static void main(String args[])
	{
		int A[] = new int [5];
		int B[];
		int x = 3;
		B = new int [x];
		int []C = new int []{1,2,3,4};
		int D[] = {1,2,3,4,5};
		
		A[0] = 50;
		A[1] = 20;
		A[2] = 90;
		A[3] = 40;
		A[4] = 10;
		
		System.out.println(A[0]);
		
		for(int i=0; i<5; i++)
		{
			System.out.println("A["+i+"] :" +A[i]);
		}
		
		double sum=0;
		for (int i=0;i<5;i++)
		{
			sum=A[i]+sum;
			
		}
		
		System.out.println(sum);
		
	}
}															