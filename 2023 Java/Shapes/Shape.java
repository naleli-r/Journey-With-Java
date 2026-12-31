//Naleli Ramashamole
//Shape class
//20 September 2023

import java.util.*;

public class Shape
{
   public String name;
   public String colour;

   public Shape(String name, String colour)
   {
      this.name = name;
      this.colour = colour; 
   } 
       
   public Shape(Shape s)         //a copy of the the parent class
   {
      this( s.name,s.colour);  
   }
      
   public String toString()      //the string representation of the string object
   {
      return name + " " + colour;  
   } 
}