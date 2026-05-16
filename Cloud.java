import javax.swing.*;
import java.awt.*;

public class Cloud 
{
  private int x; 
  private int y;
  private int r; 
  private Color c; 

   public Cloud(int xx, int yy)
   {
      x = xx; 
      y = yy; 
      r = 50 ;
      c= Color.WHITE;
   }
   
   public int getX(){
      return x;
   }

   public int getY(){
      return y;
   }
    
   public void setX(int my_x){
      x = my_x;
   }
   
   public void setY(int my_y){
      y = my_y;
   }
      
   public void drawMe(Graphics g)
   {

      g.setColor(c);
      g.fillOval(x, y, r, r);
      g.fillOval(x+(int)(.75*r), y-10, r, (int)(.25*r+r));
      g.fillOval(x+(int)(.75*r) + (int)(.75*r),y ,r, r);
   }
}
