//Naleli Ramashamole
//Number Until class
//20 September 2023

import java.util.*;

public class NumberUtils
{
   private NumberUtils()
   {
      //preventing object creation
   }
   
   public static int[] toArray(int number)
   {
      String num = String.valueOf(number);
      int length = num.length();
      int arr[] = new int[length];
      for (int i = 0; i < length; i++)
         {
            arr[i] = Integer.parseInt(Character.toString(num.charAt(i)));
         }
         return arr;
   }
   
   public static int countMatches(int numberA, int numberB)
   {
      String n1 = String.valueOf(numberA);
      String n2 = String.valueOf(numberB);
      int len = n1.length(), count = 0;
      for (int i = 0; i < len; i++)
      {
         if (n1.charAt(i) == n2.charAt(i))
         {
            count++;
         }
      }
      return count;
   }
   
   public static int countIntersect(int numberA, int numberB)
   {
      String n1 = String.valueOf(numberA);
      String n2 = String.valueOf(numberB);
      int len = n1.length(), count = 0; 
      for (int i = 0; i < len; i++)
      {
         for (int j = 0; j < len; j++)
         {
            if (n1.charAt(i) == n2.charAt(j))
            {
               count++;
            }
         }
      }
      return count;
   }
}