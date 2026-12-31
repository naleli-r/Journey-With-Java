//Question 3
//29 September 2023

import java.util.*;

public class Question3
{
   public static void main(String[] args)
   {
      Scanner input = new Scanner(System.in);
      System.out.println("Enter the vehicle manufacturer: ");
      String maker = input.nextLine();
      System.out.println("Enter the name of the vehicle owner:");
      String owner = input.nextLine();
      System.out.println("Enter the owner's gender:");
      String gender = input.nextLine();
      System.out.println("Enter the owner's programme of study:");
      String degree = input.nextLine();
      System.out.println("Enter the owner's Institution name:");
      String institution = input.nextLine();
      System.out.println("Enter the owner's hobbies:");
      String hobbies = input.nextLine();
      System.out.println("Enter the owner's age:");
      int age = Integer.parseInt(input.nextLine());
      System.out.println("Enter the number of cylinders in the engine:");
      int numCylinders = Integer.parseInt(input.nextLine());
      System.out.println("Enter the car seating capacity:");
      int passengers = Integer.parseInt(input.nextLine());
      System.out.println("Enter the weight of the car:");
      double carWeight = Double.parseDouble(input.nextLine());
      Student s = new Student(owner, age, gender, institution, degree, 2, hobbies);
      Car c = new Car(numCylinders, maker, s, passengers, carWeight);
      System.out.println(c);

      input.close();
   }
}