import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.util.ArrayList;

public class ScoreboardPanel extends JPanel
{
   private FlappyFlamingoPanel myOwner;
   private GamePanel graphics;
   private int coins; 
   private BufferedImage myImage;  
   private Graphics myBuffer;
   public static final int WIDTH = 1400;
   public static final int HEIGHT = 700;
   private static final Color BACKGROUND = new Color(179, 228, 245);
   private Leaderboard l;
   String name; 
   
   
 
   public ScoreboardPanel(FlappyFlamingoPanel p) throws Exception
   {
   
      myOwner = p; 
      myImage = new BufferedImage(WIDTH,HEIGHT, BufferedImage.TYPE_INT_RGB); 
      myBuffer = myImage.getGraphics(); 
      myBuffer.setColor(BACKGROUND);    
      myBuffer.fillRect(0,0,WIDTH, HEIGHT);
      setPreferredSize(new Dimension(1400, 700));  
      setLayout(new BorderLayout());
      graphics = new GamePanel(p);
         
      JButton newgame = new JButton("New Game");
      newgame.setFont(new Font("Tahoma", Font.BOLD, 30)); 
      newgame.addActionListener(new SwapListener());
      add(newgame, BorderLayout.NORTH);
      
      l = new Leaderboard("scores.txt");
      
   }
   
   public void paintComponent(Graphics g) 
   {
      g.drawImage(myImage, 0, 0, getWidth(), getHeight(), null); 
   
      Endscreen e = new Endscreen();
      e.drawMe(g);
      l.drawMe(g);
   }
 
   public void sendCoins(int n)
   { 
      coins = n; 
   } 
   
   public void sendName(String n)
   { 
      name = n; 
   } 
   
   private class SwapListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         myOwner.switchTwo();  
      }
   }
   
   public void update()
   { 
      try
      {
         Student s = new Student(name, coins); 
         l.update(s); 
         l = new Leaderboard("scores.txt"); 
      } 
      catch(Exception ex)
      { 
      }
   } 
   
}
 
