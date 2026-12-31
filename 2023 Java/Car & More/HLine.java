//HLine
//30 September

import java.util.*;

public class HLine extends VectorObject
 {
   int x_length;
   
   public HLine(int anId, int ax, int ay, int x_length)
   {
      super(anId, ax, ay);
      this.x_length = x_length;
   }

   public void draw(char[][] matrix)
   {
      for (int i = x; i < x_length + x; i++) 
      {
         matrix[y][i] = '*';
      }
   }
}