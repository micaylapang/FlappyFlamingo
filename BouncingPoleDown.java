import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*; 

public class BouncingPoleDown extends downPole implements BouncingPole, Animatable 
{ 
 
 private int dY; 
 private int upBound; 
 private int dX;
 
   public BouncingPoleDown(int x, int length, int b, int speed) 
   { 
      super(x, length);
      dY = speed; 
      upBound = b; 
      dX = speed;
   }
   
   
   public int getdY()
   {
      return dY;
   }

   public void setdY(int s)
   {
      dY = s;
   }
   
   public int getdX()
   {
      return dX;
   }

   public void setdX(int s)
   {
      dX = s;
   }
   
   public int getupBound()
   {
      return upBound;
   }

   public void setupBound(int b)
   {
      upBound = b;
   }

   public void bounce()  
   {
   
      if(getY() > 660)
      {
            dY *= -1;
  
      } 
      
      if(getY() < upBound)
      {
            dY *= -1;
  
      } 
      
      setLength(getLength() - dY); 
      setY(getY() + dY); 
      
   } 
   
   public void step()  
   {
      if(getX()<0)
      { 
         setX(1600); 
      } 
      setX(getX() - dX); 
      
   }
   
   
}




   