import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*; 

public class BouncingPoleUp extends upPole implements BouncingPole, Animatable
{ 
 
   private int dY; 
   private int lowBound; 
   private int dX;
 
   public BouncingPoleUp(int x, int length, int b, int speed) 
   { 
      super(x, length);
      dY = speed; 
      lowBound = b; 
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
   
   public int getlowBound()
   {
      return lowBound;
   }

   public void setlowBound(int b)
   {
      lowBound = b;
   }

   public void bounce()  
   {
   
      if(getLength() > lowBound )
      {
      
         if(dY > 0)
         {
            dY *= -1;
         }
      } 
      
      if(getLength() < 100)
      {
      
         if(dY < 0)
         {
            dY *= -1;
         }
      } 
      
      setLength(getLength() + dY); 
      
   } 
   
   public void step()  
   {
      if(getX()<0){ 
         setX(1600); 
      } 
      setX(getX() - dX); 
     
      
   }
   
   
}




