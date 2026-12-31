import java.util.*;

public class ShiftTry
{
   public CalendarTime start;
   public CalendarTime finish;
 
   public ShiftTry( CalendarTime start, CalendarTime finish) 
   {
      this.start=start;
      this.finish=finish;
   }
 
   public CalendarTime start() 
   { 
      return start;
   }
 
   public CalendarTime finish() 
   {
      return finish;
   }
 
   public boolean inWeek(Week w)
   {
      if (w.includes(start.date()) || w.includes(finish.date()))
      {
         return true;
      }
     return false;
   }
 
   public boolean includesDate(Date date)
   { 
      return 
      start.date().compareTo(date)<=0&&date.compareTo(finish.date())<=0;
   } 
   
   public Duration length() 
   {
      return finish.subtract(start);
   }
   
   public String toString() 
   {
      return start.toString() + " - " + finish.toString();
   }
   
 }