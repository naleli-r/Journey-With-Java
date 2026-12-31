//Person class
//29 September 2023

import java.util.*;

public class Person
{
   protected String name;
   protected int age; 
   protected String gender; 
      
   public Person( String name, int age, String gender)
   {
      this.name = name; 
      this.age = age; 
      this.gender = gender;
   } 
   
   public Person(Person p)
   {
      this(p.name,p.age,p.gender);
   }

   public String getName()
   {
      return this.name; 
   }
      
   public int getAge()
   {
      return this.age; 
   }
      
   public String getGender()
   {
      return this.gender; 
   }
      
   public void setName(String name1)
   {
      this.name = name1;
   }
      
   public void setAge(int age1)
   {
      this.age = age1; 
   }
      
   public void setGender(String gender1)
   {
      this.gender = gender1;
   }
} 