public class Main
{
   public static void main(String[] args)
   {
      Bank myBalance = new Bank(1502.50, 21213232, "Leo");
      System.out.println(myBalance); 
      
      myBalance.deposit(500.50);
      myBalance.withdraw(152.23);
   }
}