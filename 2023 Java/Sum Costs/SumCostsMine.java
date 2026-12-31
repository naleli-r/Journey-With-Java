//Program that calculates the sum of money input by the user
//Naleli Ramashamole
//3 August 2023


import java.util.*;

public class SumCostsMine
{
   public static void main(String[] args)
   {
      Scanner keyboard = new Scanner(System.in);
      
      String input;
      Currency r = new Currency("R", "ZAR", 100);
      Money t = new Money("R0.00", r);
      System.out.println("Enter an amount or '[D]one' to quit:");

      while (true) 
         {
            input = keyboard.nextLine().trim().toUpperCase(); //remove whitespaces in user input and turn the currency symbol into an upper case if it isn't in it
            if (input.equals("D"))
            {
                break; 
            }
            else if (input.equals("DONE"))
            {
            break;
            }        
            Money amount = new Money(input, r);
            t = t.add(amount);     //continuously adds to the total amount of money as user inputs more money

            System.out.println("Enter an amount or '[D]one' to print the sum and quit:");
         }

     String total =  t.toString(); //converts the total into a string so that it's printable
     System.out.println("Total: " + total);     
 }      
}