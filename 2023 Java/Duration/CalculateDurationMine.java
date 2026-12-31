import java.util.*;

public class CalculateDurationMine
{
   public static void main(String[] args)
   {
     Scanner keyboard = new Scanner(System.in);
     
     System.out.println("Enter time A:");    //user can input time A
     Time a = new Time(keyboard.next());
                
     System.out.println("Enter time B:");    //user can input time B
     Time b = new Time(keyboard.next()); 
              
     String ta = a.toString();               // convert times into strings so that they are printable
     String tb = b.toString();
     
     
     Duration d = b.subtract(a);      //duration between time A and time B

     

     
     System.out.println("The time " + tb + " occurs " + d.intValue("minutes") + " minutes after the time " + ta + ".");   
  
    
   }
}