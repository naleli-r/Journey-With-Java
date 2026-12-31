//Vehicle class
//29 September 2023

import java.util.*;

public class Vehicle
{
   public int cylinders;
   public String manufacturer;
   public Student owner;

   public Vehicle(int numCylinders, String manufacturer, Student owner)
   {
      this.cylinders = numCylinders;
      this.manufacturer = manufacturer;
      this.owner = new Student(owner);
   }

   public Vehicle(Vehicle v)
   {
      this(v.cylinders, v.manufacturer, v.owner);
   }

      public String toString()
      {
         return this.manufacturer + ", " + this.cylinders + " cylinders, " + "owned by " + this.owner.getName() + ", " + "a " + this.owner.getAge() + "-year old " + this.owner.getGender() + " studying " + this.owner.getProgramOfStudy() + " at " + this.owner.getNameOfInstitution() + ". " + this.owner.getName() + " likes " + this.owner.getHobbies() + ".";
      }
}