import javax.swing.*;
import java.awt.*;

public class MovingCloud extends Cloud implements Animatable
{ 
   private int dx;  
   
   public MovingCloud(int xx, int yy)
   { 
      super(xx, yy); 
      dx = 2; 
   } 
   
   public void step()  
   {
      if(getX()<0)
      { 
         setX(1600); 
      } 
      setX(getX() - dx); 
      
   }
}