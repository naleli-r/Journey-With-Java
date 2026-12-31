//Accessory Class
//29 Sept 2023

import java.util.*;

public class Accessory extends Parts
{
   public Accessory(String serialNo,String manufacturer, String colour)
   {
      super(serialNo,manufacturer,colour);  
   }
    
   public String toString()
   {
      return "Accessories: "+this.serialNo +", "+this.manufacturer+", "+this.colour;
   }
}