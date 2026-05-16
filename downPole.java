import javax.swing.*;
import java.awt.*;

public class downPole
{
   private int x;
   private int y;
   private int width;
   private int length;
   private Color c;
         
   
   public downPole(int xval, int lengthh)
   {
      x = xval; 
      length = lengthh; 
      y = 760-length; 
      width = 40;
      Color green = new Color(227, 100, 191);
      c = green; 
   }
   
   
   public int getX()
   {
      return x;
   }
   public int getY()
   {
      return y;
   }
   public int getWidth()
   {
      return width;
   }
   public int getLength()
   {
      return length;
   }
   public Color getColor()
   {
      return c;
   }
   
   public void setX(int xVal)
   {
      x = xVal;
   }
   
   public void setY(int yVal)
   {
      y = yVal;
   }
     
   public void setLength(int newLength)
   {
      length = newLength;
   }
   
   public void setWidth(int newWidth)
   {
      width = newWidth;
   }
   
   public void setColor(Color newColor)
   {
      c = newColor;
   }

   public void drawMe(Graphics g)
   {
      g.setColor(Color.BLACK); 
      g.fillRect(x-1, y-1, width+2, length+2);  
      g.setColor(c);
      g.fillRect(x, y, width, length);
      
      g.setColor(Color.BLACK); 
      g.fillRect(x-6, y-15, width+12, 17);  
      
      g.setColor(c);
      g.fillRect(x-5, y-14, width+10, 14);
      
   }
   


}