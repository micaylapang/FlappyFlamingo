import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.util.ArrayList;
import javax.swing.JLabel;


public class FlappyFlamingoPanel extends JPanel 
{
   JLabel distance;
   JLabel highscore;
   JLabel coins;
   private int coinCount;
   private int scoreCount;
   GamePanel gfx;
   JFrame myOwner;
   ScoreboardPanel scoreboard;
   WelcomePanel welcome; 
   String name; 

   public FlappyFlamingoPanel(JFrame f) throws Exception
   {
      myOwner = f; 
      
      setLayout(new BorderLayout());
      
      gfx = new GamePanel(this);    
      scoreboard = new ScoreboardPanel(this);  
      welcome = new WelcomePanel(this); 
      add(welcome); 
   }
      
   public void startGame()
   { 
      remove(welcome); 
      add(gfx);  
      repaint();
      revalidate();
      myOwner.pack();
      gfx.requestFocusInWindow(); 
   } 
      
   public void switchOne() 
   {
      remove(gfx);
      coinCount = gfx.getCoins();
      name = welcome.getName();
      scoreboard.sendName(name); 
      scoreboard.sendCoins(coinCount);
      scoreboard.update(); 
      add(scoreboard);
      repaint();
      revalidate();
      myOwner.pack(); 
      scoreboard.requestFocusInWindow(); 
   }
   
   public void switchTwo()
   { 
      remove(scoreboard);
      reset();
      add(welcome);
      repaint();
      revalidate();
      myOwner.pack();
      welcome.requestFocusInWindow();   
   }
   
   public void reset() 
   { 
      gfx = new GamePanel(this); 
      gfx.requestFocusInWindow(); 
   }
   
}
