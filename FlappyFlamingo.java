import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class FlappyFlamingo extends Flamingo implements Animatable
{

   private int dx,dy;


   public FlappyFlamingo(int xx, int yy, ImageIcon i)
   {
      super(xx, yy, i);
      dx=1;
      dy=1;
   
   }
   
   public void step()
   {
      //y += dy;
   }
   
   public void jump()
   { 
      dy = -5;
      setY(getY() +dy); 
      //y += dy;
   } 
   
   public void fall()
   {
      setY(getY() - 10);
      setY(getY()+dy);
      dy += 1 ; 
   }
   
   public void setdx(int x){
      dx=x;
   }
   public void setdy(int y){
      dy=y;
   }


   public boolean gameOver()
   { 
      if(getY()>=700)
      { 
         return true;
      } 
      return false; 
   }
  
   public boolean hitsupPole(BouncingPoleUp p)
   {
      int fX = getX(); 
       
      int poleX = p.getX();
      int poleY = p.getY();
   
      if(getY() <= p.getLength()+16) 
      {
         if(fX+100>=poleX && poleX>=fX)
         {
            return true;
         }
      }
      return false;
   
   }
   
   public boolean hitsdownPole(BouncingPoleDown p)
   {
      int fX = getX(); 
      int fY = getY();
      int pX = p.getX();
      int pY = p.getY();
      
      if(fY+125>=pY)
      {
         if(fX+100>pX && fX<=pX){ 
            return true; 
         } 
         if(fX>=pX && pX<=fX+100)
         { 
            return true;
         }
      }
   
      return false;
   
   }
   
  
}