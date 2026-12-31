public class Car
{
   public String colour;
   public String model;
   public int year;
   public int seats;
   public double petrol;
   
   public Car(String carColour, String make, int yearMade, int seatsInCar, double initialPetrol)
   {
      colour = carColour;
      model = make;
      year = yearMade;
      seats = seatsInCar;
      petrol = initialPetrol;
   }
   
   public void noOfSeats(int extraSeats)
   {
      seats += extraSeats;
      System.out.println("My car has " + seats + " seats.");
   }
   
   public void colourOfWheels(String colour)
   {
      System.out.println("I want the colour of my wheels to be " + colour + ".");
   }
   
   public void petrolInCar(double gas)
   {
      System.out.println("The car initially had " + petrol + " litres of petrol.");
      petrol += gas;
      System.out.println("It was later filled with " + gas + " litres and now has " + petrol + " litres of petrol in it."); 
   }
   
   public void newColour(String carColour)
   {
      colour = carColour;
      System.out.println("I got the car repainted and the new colour is " + colour);
   }
   
   public String toString()
   {
      return "I own a " + colour + " " + model + " made in the year " + year + ".";
   }
}