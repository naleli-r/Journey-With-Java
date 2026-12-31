public class Bank
{
   public double balance;
   public int accNum;
   public String name;
   
   public Bank(double bankBalance, int accountNumber, String accHolderName)
   {
      balance = bankBalance;
      accNum = accountNumber;
      name = accHolderName;
   }
   
   
   public void deposit(double amountDeposited)
   {
      balance += amountDeposited;
      System.out.println("You have deposited " + amountDeposited + " and your new balance is " + balance + ".");
   }
   
   public void withdraw(double amountWithdrew)
   {  
      balance -= amountWithdrew;
      System.out.println("You withdrew " + amountWithdrew + " and your new balance is " + balance + ".");
   }
   
   public String toString()
   {
     return "The account belonging to Mx. " + name + " with account number " + accNum + " has a balance of " + balance + ".";
   }
}
