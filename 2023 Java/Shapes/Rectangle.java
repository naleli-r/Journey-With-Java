//Naleli Ramashamole
//Rectangle class
//20 September 2023

import java.util.*;

public class Rectangle  extends  Shape
{
   double width;
   double length;         //instance variables of the child class are created
      
   public Rectangle(String name, String colour, double length,double width) 
   {      
      super(name, colour);
      this.width = width; 
      this.length = length;
   }
   
   public Rectangle( Rectangle copy) 
   {
      this(copy.name,copy.colour,copy.width,copy.length);
   }

   public String toString() //the string representation of the rectangle object
   {
      return super.toString()+ " Length " + this.length +" Width " +  this.width;    
   }
}