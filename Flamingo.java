import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class Flamingo 
{
   private int x;
   private int y;
   private ImageIcon myImage;

   public Flamingo(int xx, int yy, ImageIcon i)
   {
      x=xx;
      y=yy;
      myImage=i;
   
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
      g.drawImage(myImage.getImage(),x, y, 100, 125,null);
   }
    
     
}