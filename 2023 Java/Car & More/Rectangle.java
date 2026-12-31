//Rectangle
//30 September

import java.util.*;

public class Rectangle extends VectorObject 
{
   int x_length;
   int y_length;

   public Rectangle(int anId, int ax, int ay, int x_length, int y_length) 
   {
      super(anId, ax, ay);
      this.x_length = x_length;
      this.y_length = y_length;
   }
   
   public void draw(char[][] matrix)
   {
      for (int i = y; i < y_length + y; i++)
      {
         for (int j = x; j < x_length + x; j++) 
         {
            matrix[i][j] = '*';
         }

      }

   }
}