import java.util.Scanner;
public class CashPayment implements Payment
{
  public double getAmount()
  {
    Scanner sc1=new Scanner(System.in);
    System.out.println("Taking Cash Payment");
    System.out.println("input the amount to cash amount :");
    double amount=sc1.nextDouble();
     return amount;
   }
}