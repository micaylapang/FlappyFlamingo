import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class Endscreen
{
   private int x;
   private int y;

   public Endscreen()
   {
      x=0;
      y=0;
   }

   public void drawMe(Graphics g)
   {
      ImageIcon bg = new ImageIcon("endscreen.png"); 
      g.drawImage(bg.getImage(),x, y, 1400, 700,null);
   }
}