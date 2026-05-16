import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.util.ArrayList;
import java.lang.Math;

public class GamePanel extends JPanel 
{

   public static final int WIDTH = 1600;
   public static final int HEIGHT = 760;
   private static final Color BACKGROUND = new Color(179, 228, 245);
   private BufferedImage myImage;  
   private Graphics myBuffer;
   private Timer t;
   private ArrayList<Animatable> animationObjects;
   private ArrayList<BouncingPole> bouncingPoleObjects;
   private ArrayList<BouncingPoleUp> bouncingPoleUpObjects;
   private ArrayList<BouncingPoleDown> bouncingPoleDownObjects;
   private ArrayList<MovingCoin> movingCoinObjects; 
   private int FrameCount; 
   private FlappyFlamingo flamingo; 
   private boolean space; 
   private LightningBolt bolt;
   private int coinCount; 
   private int score;
   public boolean input;
   public boolean invisible;  
   public boolean hits;  
   private FlappyFlamingoPanel myOwner;

   public GamePanel(FlappyFlamingoPanel p)
   {
      myOwner = p;
      addKeyListener(new Key());        
      setFocusable(true);         
      space = false;
      input = true;
      hits = false; 
      FrameCount = 0; 
      myImage = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB); 
      myBuffer = myImage.getGraphics(); 
      myBuffer.setColor(BACKGROUND);    
      myBuffer.fillRect(0,0,WIDTH, HEIGHT);
      setPreferredSize(new Dimension(1600, 760));
      
      animationObjects = new ArrayList<Animatable>();  
      bouncingPoleObjects = new ArrayList<BouncingPole>();
      bouncingPoleUpObjects = new ArrayList<BouncingPoleUp>();
      bouncingPoleDownObjects = new ArrayList<BouncingPoleDown>();
      movingCoinObjects = new ArrayList<MovingCoin>(); 
      
      for(int x = 0; x<1600; x+=200)
      {
         MovingCloud cloud = new MovingCloud(x,75);
         animationObjects.add(cloud); 
      } 
   
      for(int x = 400; x < 2000; x+=400)
      { 
         int length = (int)(100 + Math.random() * (150));
         BouncingPoleUp up = new BouncingPoleUp(x, length, length+75, 3);
         animationObjects.add(up); 
         bouncingPoleUpObjects.add(up); 
         bouncingPoleObjects.add(up);
         
         int lengthh = (int)(100 + Math.random() * (75));
         BouncingPoleDown down = new BouncingPoleDown(x, lengthh, 510, 3);
         animationObjects.add(down); 
         bouncingPoleDownObjects.add(down);
         bouncingPoleObjects.add(down); 
      }
      
      ImageIcon c = new ImageIcon("coin.png");
      for (int x = 400; x < 2000; x+=400)
      {
      
         int l = (int)(340 + Math.random() * (100));
         RegularCoin coin = new RegularCoin(x, l, c);
         animationObjects.add(coin); 
         movingCoinObjects.add(coin); 
      }
      
      ImageIcon dub = new ImageIcon("x2.png"); 
      int l = (int)(100 + Math.random() * (600));
      DoubleCoin dubcoin = new DoubleCoin(1800, l, dub); 
      animationObjects.add(dubcoin);
      movingCoinObjects.add(dubcoin); 
      
      ImageIcon lightning = new ImageIcon("lightning.png"); 
      int h = (int)(100 + Math.random() * (600));
      bolt = new LightningBolt(1400, h, lightning); 
      animationObjects.add(bolt);
      
      SidePole sidepole = new SidePole(); 
      animationObjects.add(sidepole);
      
      ImageIcon img = new ImageIcon("flamingo.png");
      flamingo = new FlappyFlamingo(150, 300, img);
      animationObjects.add(flamingo); 
     
      t = new Timer(0, new AnimationListener()); 
      
      animate(); 
     
   }
  
   public int getCoins()
   { 
      return coinCount;
   }
   
   public int getScore()
   { 
      return score;
   }
   
   public void speed()
   { 
      for(BouncingPole bouncingPoleObject : bouncingPoleObjects)
      {
         int s = bouncingPoleObject.getdX() + 1; 
         bouncingPoleObject.setdX(s);  
      }
   } 
 
   public void paintComponent(Graphics g)  
   {
      g.drawImage(myImage, 0, 0, getWidth(), getHeight(), null);    
   }
  
   public void animate()
   {
      myBuffer.setColor(BACKGROUND);
      myBuffer.fillRect(0,0,WIDTH, HEIGHT);
      
      flamingo.fall(); 
      
      
      for(BouncingPole bouncingPoleObject : bouncingPoleObjects)
      {
         bouncingPoleObject.bounce();  
      }
     
      for(BouncingPoleUp bouncingPoleUpObject : bouncingPoleUpObjects)
         if(flamingo.hitsupPole(bouncingPoleUpObject) == true) 
         { 
            collided(); 
         }
         
      for(BouncingPoleDown bouncingPoleDownObject : bouncingPoleDownObjects)
         if(flamingo.hitsdownPole(bouncingPoleDownObject) == true) 
         { 
            collided(); 
         }
         
      if(bolt.hits(flamingo) == true && hits == false)
      { 
         bolt.invisible(); 
         speed(); 
         hits = true; 
      } 
      
      if(hits == true && bolt.getX()<0)
      { 
         bolt.restore(); 
         hits = false ; 
      } 
           
      
      for(MovingCoin movingCoinObject : movingCoinObjects){ 
         { 
            movingCoinObject.spin(); 
         } 
      }
      
      for(MovingCoin movingCoinObject : movingCoinObjects){ 
         if(movingCoinObject.collectsCoin(flamingo) == true && invisible == false) 
         { 
            int x = movingCoinObject.getVal(); 
            movingCoinObject.invisible(); 
            invisible = true; 
            collected(x);
         
         } 
      }
      
      for(MovingCoin movingCoinObject : movingCoinObjects){ 
         if(invisible == true && movingCoinObject.getX() < 0) 
         { 
            movingCoinObject.restore(); 
            invisible = false; 
         
         } 
      }
      
      for(Animatable animationObject : animationObjects)
      { 
         animationObject.step(); 
         animationObject.drawMe(myBuffer); 
      }
     
      repaint();
      
      FrameCount += 1; 
      myBuffer.setFont(new Font("Serif", Font.BOLD, 50)); 
      myBuffer.setColor(new Color(214, 9, 9));
      score = FrameCount/100;
      myBuffer.drawString(" " + score + " m", 10, 55);
      myBuffer.setFont(new Font("Serif", Font.BOLD, 30)); 
      myBuffer.setColor(Color.BLACK);
      myBuffer.drawString("Coins: "+ coinCount, 20, 110);
      
      if(flamingo.gameOver() == true) 
      { 
         t.stop(); 
         myOwner.switchOne();
      }  
      
   }
      
   public void collided() 
   { 
      input = false; 
   }  
   
   public void collected(int x)
   { 
      coinCount += x; 
     
   } 
   
   private class AnimationListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)  
      {
         animate(); 
      }
   }
 
   private class Key extends KeyAdapter //Make ONE class that EXTENDS KeyAdapter, and tell it what to do when keys are pressed or released
   {
      public void keyPressed(KeyEvent e) //Make ONE method for key presses; this is overridden, and will be called whenever a key is pressed
      {
         if(e.getKeyCode() == KeyEvent.VK_SPACE && space==false) 
         { 
            t.start(); 
            space = true; 
         }
         
         if(e.getKeyCode() == KeyEvent.VK_SPACE && space==true && input == true) 
         { 
            flamingo.jump();
         }
         
         if(e.getKeyCode() == KeyEvent.VK_S) 
         { 
            myOwner.startGame();
         }
      }   
   }
       

}


