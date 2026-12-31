//Box Class
//29 September 2023

import java.util.*;

public class Box extends Parts
{
   int memory; 
   
   public Box(String serialNo,String manufacturer, String colour,int memory)
   {
      super( serialNo, manufacturer,colour);
      this.memory = memory; 
   }

   public int getMemory()
   {
      return this.memory;
   }
   
   public void setMemory(String otherMemory)
   {
      this.memory = memory; 
   }

   public String toString()
   {
      return "Box: " + super.serialNo +", "+ super.manufacturer+", "+ super.colour+", "+this.memory; 
   }
}