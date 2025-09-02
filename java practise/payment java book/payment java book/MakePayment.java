public class MakePayment
{
  public static void main(String args[])
  {
    PaymentEngine pe=new PaymentEngine();
    BkashPayment bp=new BkashPayment();
    CashPayment cp=new CashPayment();
    pe.accept(bp);
    pe.accept(cp);
    
  }
}