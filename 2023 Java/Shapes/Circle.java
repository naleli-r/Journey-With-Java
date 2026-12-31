//Naleli Ramashamole
//Cirlce class
//20 September 2023

import java.util.*;

public class Circle extends Shape 
{
   double radius; 
       
   public Circle(String name, String colour, double radius) //cicrle constructor
   {
      super(name,colour);                                   //allows one to get both methods and instance variables from the parent class 
      this.radius = radius ;
   }
  
   public Circle(Circle copy)                              //a copy of the circle constructor 
   {
      this(copy.name,copy.colour,copy.radius);
   }
       
   public String toString()                               //the string representation of the circle object
   {
       return name + " " + colour + " " +"Radius "+ radius; 
   } 
} 