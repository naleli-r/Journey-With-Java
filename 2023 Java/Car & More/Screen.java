//Screen Class
//29 September 2023

import java.util.*;

public class Screen extends Parts 
{
   int size; 
      
   public Screen (String serialNumber,String manufacturer, String colour, int size)
   {
      super(serialNumber,manufacturer,colour); 
      this.size = size; 
   }

   public int getSize()
   {
      return this.size;
   }

   public void setSize(int otherSize)
   {
      this.size = otherSize; 
   }

   public String toString()
   {
      return "Screen: "+ this.serialNo +", "+this.colour+", "+this.manufacturer+", "+this.size;
   }
}
