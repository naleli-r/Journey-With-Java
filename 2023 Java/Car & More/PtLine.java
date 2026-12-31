//PtLine
//30 September

import java.util.*;

public class PtLine extends VectorObject 
{
   int x1;
   int y1;
   
   public PtLine(int anId, int ax, int ay, int x1, int y1)
   {
      super(anId, ax, ay);
      this.x1 = x1;
      this.y1 = y1;
   }

   public void draw(char[][] matrix) 
   {
      boolean steep;
      int y0 = y;
      int x0 = x;
      int x1 = this.x1;
      int y1 = this.y1;
      int ys = -1;
      steep = Math.abs(y1 - y0) > Math.abs(x1 - x0);
            
      if (steep) 
      {
         int temp = x0;
         x0 = y0;
         y0 = temp;
         
         temp = x1;
         x1 = y1;
         y1 = temp;

      }

      if (x0 > x1) 
      {
         int temp = x0;
         x0 = x1;
         x1 = temp;
          
         temp = y0;
         y0 = y1;
         y1 = temp;
      }

      if (y0 < y1) 
      {
         ys = 1;
      }

      float m = Math.abs(y1 - y0) / (float) (x1 - x0);
      int y = y0;
      float error = 0;
            
      for (int x = x0; x <= x1; ++x)
      {
         if (steep)
         {
            matrix[x][y] = '*';
         }

         else 
         {
            matrix[y][x] = '*';
         }

         error += m;

         if (error > 0.5) 
         {
            y += ys;
            error -= 1;
         }
      }
  }
}
