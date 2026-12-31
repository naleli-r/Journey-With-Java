import java.util.*;

public class Employee
{
   private String name;
   private String uid;
   private CalendarTime calendar;
   private ArrayList<Shift> shifts;
   
   public Employee(String name, String uid)
   {
      this.name = name;
      this.uid = uid;
      this.shifts = new ArrayList<Shift>();
   }
   
   public String name()
   {
      return this.name;
   }
   
   public String UID()
   {
      return this.uid;
   }
   
   public void signIn(Date date, Time time)
   {
      calendar = new CalendarTime(date,time);   
   }
   
   public void signOut(Date date, Time time)
   {
      shifts.add(new Shift(calendar, new CalendarTime(date,time)));
      calendar =  null;
   }
   
   public boolean present()
   {
       return calendar != null;   
   }
   
   public boolean worked(Date date)
   {
      for (Shift s : shifts){
        if (s.includesDate(date)) 
         return true;
      }  
      return false; 
   }
   
   public boolean worked(Week w)
   {
      for (Shift time : shifts){
        if (time.inWeek(w)) 
         return true;
      }  
      return false;
   }
   
   public List<Shift> get(Date date)
   {
      ArrayList<Shift> date_shifts = new ArrayList<Shift>();
      for(Shift a: shifts)
      {
         if (a.includesDate(date))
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