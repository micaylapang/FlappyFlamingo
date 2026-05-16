import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class Startingscreen
{
   private int x;
   private int y;

   public Startingscreen()
   {
      x=0;
      y=0;
   }

   public void drawMe(Graphics g)
   {
      ImageIcon bg = new ImageIcon("startingscreen.png"); 
      g.drawImage(bg.getImage(),x, y, 1200, 700,null);
   }
}