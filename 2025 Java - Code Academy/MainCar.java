public class MainCar
{
   public static void main(String agrs[])
   {
      Car myCar = new Car("black", "Suzuki Jimny", 2025, 2, 55.5);
      System.out.println(myCar);
      
      myCar.noOfSeats(3);
      myCar.colourOfWheels("black");
      myCar.petrolInCar(90.2);
      myCar.newColour("white");
   }
}