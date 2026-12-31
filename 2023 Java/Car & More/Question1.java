//Question 1
//29 September

import java.util.*;

public class Question1
{
   public static void main(String[] args)
   {
      Scanner input = new Scanner(System.in);
      ArrayList<Parts> array = new ArrayList<Parts>();     
      System.out.println("Welcome to Great International Technology");
      String option = "";

      while (!option.equals("Q")) 
      {
         System.out.println("MENU: add (B)ox, add (S)creen, add (A)ccessories, (D)elete, (L)ist, (Q)uit");
         option = input.nextLine().toUpperCase();

         String number;
         String colour;
         int size;
         switch (option) 
         {
            case "B":
            System.out.println("Enter the serial number");
            number = input.nextLine();  
            System.out.println("Enter the manufacturer");
            String manufacturer = input.nextLine();
            System.out.println("Enter the colour");
            colour = input.nextLine();
            System.out.println("Enter the amount of memory (MB)");
            int memory = Integer.parseInt(input.nextLine());
            Box box = new Box(number, manufacturer, colour, memory);
            System.out.println("Done");
            array.add(box);
            break;
               
            case "S":
            System.out.println("Enter the serial number");
            number = input.nextLine();
            System.out.println("Enter the manufacturer");
            manufacturer = input.nextLine();
            System.out.println("Enter the colour");
            colour = input.nextLine();
            System.out.println("Enter the screen size in inches");
            size = Integer.parseInt(input.nextLine());
            Screen screen= new Screen(number,manufacturer,colour,size);
            System.out.println("Done");
            array.add(screen);
            break;
               
            case "A":
            System.out.println("Enter the serial number");
            number = input.nextLine();
            System.out.println("Enter the manufacturer");
            manufacturer = input.nextLine();
            System.out.println("Enter the colour");
            colour = input.nextLine();
            Accessory access = new Accessory(number,manufacturer,colour);
            System.out.println("Done");
            array.add(access);
            break;
               
                  
            case "D":
            System.out.println("Enter the serial number");
            number = input.nextLine();
            boolean delete = false; 
               
            for(int i = 0; i < array.size();++i)
            {
               if( array.get(i).serialNo.equals(number))
                  {
                     array.remove(i);
                     delete = true; 
                     break;
                  }
                  
            }
            
            if (delete) 
            {
               System.out.println("Done");   
            }
                
            else
            { 
               System.out.println("Not found"); 
            }
               break;
               
            case "L":
            for(Parts i : array)
            {
               System.out.println(i);         
            }
            
            System.out.println("Done");
            break;
         }
      }     
   }
}