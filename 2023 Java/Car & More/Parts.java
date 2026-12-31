//Class containing computer parts 
//29 September 2023

import java.util.*;

public class Parts
{
   protected String serialNo; 
   protected String manufacturer; 
   protected String colour;
  
   public Parts(String serialNo, String manufacturer, String colour)
   {
      this.serialNo = serialNo;
      this.manufacturer = manufacturer;
      this.colour = colour; 
   }
  
   public String getSerialNo()
   {
      return this.serialNo;
   }
  
   public String getManufacturer()
   {
      return this.manufacturer;  
   }
  
  public String getColour()
  {
      return this.colour; 
  }

  public void setSerialNo(String serialNo)
  {
      this.serialNo = serialNo;  
  }
  
  
  public void setManufacturer(String manufacturer)
  {
      this.manufacturer = manufacturer; 
  }
  
  public void getColour(String colour)
  {
      this.colour = colour; 
  }

  
  public String toString() 
  {
      return this.serialNo + ", " + this.manufacturer + ", "+this.colour;
  }
}