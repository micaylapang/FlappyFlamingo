import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*; 

public class SidePole implements Animatable
{ 
private Color c;
private int dX;
private int x;
 
   public SidePole() 
   { 
    Color cc = new Color(227, 100, 191);
    c = cc;
    dX = 3;
    x = 0;
   }
      
   public int getX()
   {
      return x;
   }
   
   public void setX(int xVal)
   {
      x = xVal;
   }
   
   public void step()  
   {

      setX(getX() - dX); 
 
   }
   
    public void drawMe(Graphics g)
   {
      g.setColor(Color.BLACK); 
      g.fillRect(x, 415, 252, 30);  
      g.setColor(c);
      g.fillRect(x, 416, 250, 28);
      
      g.setColor(Color.BLACK); 
     // g.fillRect(x-6, y-15, width+12, 17);  
      
      g.setColor(c);
      //g.fillRect(x-5, y-14, width+10, 14);
      
   }
   
   
}




