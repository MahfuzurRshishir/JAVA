import java.util.Scanner;
public class BkashPayment implements Payment
{
  public double getAmount()
  {
    Scanner sc= new Scanner(System.in);
    System.out.println("Taking Bkash Payment");
    System.out.print("input the amount to bkash payment :");
    double amount=sc.nextDouble();
    return amount;
    
    
     
   }
}