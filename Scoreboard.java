import javax.swing.*;
import java.awt.*;

public class Scoreboard
{
   private int coins;
   private int score;
   private int best; 
   private int x; 
   private int y; 

         
   public Scoreboard(int xx, int yy, int coinss, int scoree, int bestt)
   {
      x = xx;
      y = yy;
      coins = coinss; 
      score  = scoree;  
      best = bestt; 
   }
   
      public void drawMe(Graphics g)
   {
      g.setColor(new Color(240,204,234)); 
      g.fillRoundRect(x, y, 400, 400, 50, 30);
      
      g.setFont(new Font("Serif", Font.BOLD, 40));  
      g.setColor(Color.BLACK);
      g.drawString("SCOREBOARD", x+45, y+50);
      g.setFont(new Font("Serif", Font.BOLD, 25));
      g.drawString("Coins:  " + coins, x+40, y+140);
      g.drawString("Distance:   " + score + "m", x+40, y+240);
      g.drawString("Best:   " + best, x+40, y+340);
      
   }
   


}