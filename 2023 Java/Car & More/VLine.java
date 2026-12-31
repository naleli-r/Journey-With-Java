//VLine
//30 September

import java.util.*;

public class VLine extends VectorObject 
{
   int y_length;

   public VLine(int anId, int ax, int ay, int y_length) 
   {
      super(anId, ax, ay);
      this.y_length = y_length;
   }

   public void draw(char[][] matrix) 
   {
      for (int i = y; i < y_length + y; i++) 
      {
         matrix[i][x] = '*';
      }
   }
}