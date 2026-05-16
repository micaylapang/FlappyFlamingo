import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class WelcomePanel extends JPanel
{
   private FlappyFlamingoPanel myOwner;
   private BufferedImage myImage;  
   private Graphics myBuffer;
   public static final int WIDTH = 1400;
   public static final int HEIGHT = 700;
   private static final Color BACKGROUND = new Color(179, 228, 245);
   JTextField name; 
   String n; 
 
   public WelcomePanel(FlappyFlamingoPanel p)
   {
   
      myOwner = p;  
      myImage = new BufferedImage(WIDTH,HEIGHT, BufferedImage.TYPE_INT_RGB); 
      myBuffer = myImage.getGraphics(); 
      myBuffer.setColor(BACKGROUND);    
      myBuffer.fillRect(0,0,WIDTH, HEIGHT);
      setPreferredSize(new Dimension(1200, 700));
      Startingscreen s = new Startingscreen(); 
      
      setLayout(new BorderLayout());
      
      JPanel southpanel = new JPanel();
      southpanel.setLayout(new GridLayout(1, 3));
      JButton savescore = new JButton("Start Game!");
      savescore.setFont(new Font("Tahoma", Font.BOLD, 30));
      savescore.addActionListener(new StartListener());
      JLabel namee = new JLabel("Enter your name:");
      namee.setFont(new Font("Tahoma", Font.BOLD, 25));
      namee.setHorizontalAlignment(SwingConstants.CENTER);
      southpanel.add(namee); 
      name = new JTextField(" ");
      southpanel.add(name);
      southpanel.add(savescore);
      add(southpanel, BorderLayout.SOUTH);
    
   }
   
   public void paintComponent(Graphics g)  
   {
     Startingscreen s = new Startingscreen(); 
     s.drawMe(g);
   }
      
   private class StartListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         myOwner.startGame();  
      }
   }
   
   public String getName() 
   { 
   n = name.getText(); 
   return n; 
   } 
  
}
 
