//Car object that inherits from Vehicle object
//29 September 2023

import java.util.*;

public class Car extends Vehicle
{
   int capacity;
   double weight;

   public Car(int numCylinders, String maker, Student owner, int capacity, double weight)
   {
      super(numCylinders, maker, owner);
      this.capacity = capacity;
      this.weight = weight;
   }

   public Car(Car c)
   {
      this(c.cylinders, c.manufacturer, c.owner, c.capacity, c.weight);
   }

   public String toString()
   {
      return super.toString() + "\nThe car is a " + this.capacity + "-seater weighing " + this.weight + " kg";
   }
}