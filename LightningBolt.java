import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class LightningBolt extends Lightning implements Animatable
{
   private int dx; 
   private double cx; 

   public LightningBolt(int xval, int yval, ImageIcon i)
   {  
      super(xval, yval, i);
      dx=3;
      cx = 6; 
   }
   
   public void step()  
   {
      if(getX()<0)
      { 
         setX(1600); 
      } 
      setX(getX() - dx); 
   }
   
   public void invisible() 
   {
      setWidth(0); 
      setHeight(0); 
   } 
   
   public void restore() 
   {
      setWidth(64); 
      setHeight(50); 
   } 
   
   public void setdx(int x){
      dx=x;
   }
   public int getdx(){
      return dx;
   }

   public boolean hits(Flamingo f)
   { 
      int fX = f.getX(); 
      int fY = f.getY(); 
      
      if(fX+75 >= getX() && fX <= getX()+64)
      { 
         if(fY+105>=getY() && getY()>=fY)
         { 
            return true; 
         } 
      }
      return false; 
   } 
   
}