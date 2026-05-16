import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.util.ArrayList;



public class FlappyFlamingoDriver
{
   public static void main(String[] args) throws Exception
   { 
      JFrame frame = new JFrame("FlappyFlamingo");
      frame.setLocation(20, 20);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setContentPane(new FlappyFlamingoPanel(frame));
      frame.pack(); 
      frame.setVisible(true);
   }
}