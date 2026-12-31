//Naleli
//program
//date

import java.util.*;

public class EmployeeTry 
{  
   private String name;
   private String ID;
   private CalendarTime cTime;
   private ArrayList<Shift> shifts;
   
   public Employee(String name, String uid)
   {
      this.name = name;
      this.ID = ID;
      this.shifts = new ArrayList<Shift>();
   }
   
   public String name()
   {
      return this.name;
   }
   
   public String UID()
   {
      return this.ID;
   }
   
   public void signIn(Date d, Time t)
   {
      cTime = new CalendarTime(d,t);   
   }
   
   public void signOut(Date d, Time t)
   {
      shifts.add(new Shift(calendarTime, new CalendarTime(d,t)));
      cTime =  null;
   }
   
   public boolean present()
   {
       return cTime != null;   
   }
   
   public boolean worked(Date d)
   {
      for (Shift s : shifts){
        if (s.includesDate(d)) 
         return true;
      }  
      return false; 
   }
   
   public boolean worked(Week w)
   {
      for (Shift t : shifts){
        if (t.inWeek(w)) 
         return true;
      }  
      return false;
   }
   
   public List<Shift> get(Date d)
   {
      ArrayList<Shift> date_shifts = new ArrayList<Shift>();
      for(Shift a: shifts)
      {
         if (a.includesDate(d))
         {
            date_shifts.add(a);
         }
      }
         return date_shifts;
        }
   

   public List<Shift> get(Week w)
   {
      ArrayList<Shift> date_shifts = new ArrayList<Shift>();
      for(Shift a: shifts)
      {
         if (a.inWeek(w))
         {
            date_shifts.add(a);
         }
        }  return date_shifts;

   }
   
  public Duration hours(Week w)
  {
      Duration total = new Duration("hour",0);
      for (Shift i:shifts)
      {
         if(i.inWeek(w))
         {
            total = total.add(i.length());
         }
      } 
      return total;
  } 
   
}
}