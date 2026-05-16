import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class Lightning
{
   private int x;
   private int y;
   private ImageIcon myImage;
   private int width;
   private int height; 

   public Lightning(int xval, int yval, ImageIcon i)
   {
      x=xval;
      y=yval;
      myImage=i; 
      width = 64; 
      height = 50; 
   }

   public int getX(){
      return x;
   }

   public int getY(){
      return y;
   }
   
   public int getWidth(){
      return width;
   }
   public int getHeight(){
      return height;
   }
   
   
   public void setX(int my_x){
      x = my_x;
   }
   public void setWidth(int my_w){
      width = my_w;
   }
   public void setHeight(int my_h){
      height = my_h;
   }

   public void setY(int my_y){
      y = my_y;
   }

   public void drawMe(Graphics g)
   {
      g.drawImage(myImage.getImage(),x, y, width, height,null);
   }
}