//Student class
//29 September 2023

import java.util.*;

public class Student extends Person
{
   private String nameOfInstitution;
   private String programOfStudy;
   private int yearOfStudy;
   private String hobbies;

   public Student(String name, int age, String gender, String nameOfInstitution, String programOfStudy, int yearOfStudy, String hobbies)
   {
      super(name, age, gender);
      this.nameOfInstitution = nameOfInstitution;
      this.programOfStudy = programOfStudy;
      this.yearOfStudy = 0;
      this.hobbies = hobbies;

   }

   public Student(Student s)
   {
      this(s.name, s.age, s.gender, s.nameOfInstitution, s.programOfStudy, s.yearOfStudy, s.hobbies);
   }

   public String getNameOfInstitution()
   {
      return this.nameOfInstitution;
   }

   public String getProgramOfStudy()
   {
      return this.programOfStudy;
   }

   public int getYearOfStudy()
   {
      return this.yearOfStudy;
   }

   public String getHobbies()
   {
      return this.hobbies;
   }

   public void setNameOfInstitution(String otherInstitution)
   {
      this.nameOfInstitution = otherInstitution;
   }

   public void setProgramOfStudy(String OtherDegree)
   {
      this.programOfStudy = OtherDegree;
   }

   public void setYearOfStudy(int OtherYear)
   {
      this.yearOfStudy = OtherYear;
   }

   public void setHobbies(String otherHobbies) 
   {
      this.hobbies = otherHobbies;
   }
}