import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class RegularCoin extends Coin implements Animatable, MovingCoin 
{
   private int dx; 
   private double cx; 

   public RegularCoin(int xval, int yval, ImageIcon i)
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
   
   public void spin() 
   { 
      if(getWidth()== 64 )
      { 
      cx = -4; 
      } 
    
      if(getWidth()==0)
      { 
         cx=4;   
      }
      
      setWidth((int)(cx + getWidth()));
      setX(getX()+(int)(cx*-1)/2);
   
   } 
  
   public void flip()
   { 
      setX(getX() + 64 ); 
      setWidth(-1* getWidth());
   } 
   
   public void setdx(int x){
      dx=x;
   }
   public int getdx(){
      return dx;
   }

   public boolean collectsCoin(Flamingo f)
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
   
   public int getVal()
   { 
   return 1; 
   } 
}