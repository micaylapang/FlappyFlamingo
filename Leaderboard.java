import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;

public class Leaderboard
{
   private int coins;
   private String name;
   private int x; 
   private int y; 
   Student one;
   Student two; 
   Student three; 
   Student myS; 
   
   String nameOne; 
   String nameTwo; 
   String nameThree; 
   StudentArray arr; 

         
   public Leaderboard(String filename) throws Exception
   {
      x = 500;
      y = 150; 
     
      arr = new StudentArray(filename); 
      arr.sortMe(); 
      one = arr.getArray()[0]; 
      nameOne = one.toString(); 
      two = arr.getArray()[1]; 
      nameTwo = two.toString(); 
      three = arr.getArray()[2]; 
      nameThree = three.toString(); 
      
   }
   
   public void drawMe(Graphics g)
   {
      g.setColor(new Color(179,228,245)); 
      g.fillRoundRect(x, y, 400, 325, 50, 30);
      
      g.setFont(new Font("Serif", Font.BOLD, 40));  
      g.setColor(Color.BLACK);
      g.drawString("LEADERBOARD", x+45, y+50);
      g.setFont(new Font("Serif", Font.BOLD, 25));
      g.drawString("#1: " + nameOne, x+40, y+125);
      g.drawString("#2:  " + nameTwo, x+40, y+200);
      g.drawString("#3:  " + nameThree, x+40, y+275);
      
   }
   
   public void update(Student s)
   { 
      try{
         myS = s; 
         coins = myS.getCoins(); 
         if(coins>three.getCoins() && coins<=two.getCoins())
         {  
            saveThree(); 
         } 
         if(coins>two.getCoins() && coins<=one.getCoins())
         { 
            saveTwo(); 
         } 
         if(coins>one.getCoins())
         { 
            saveOne();
         } 
      } 
      
      catch(Exception ex)
      {
      }
   }
   

   public void saveThree() throws Exception
   { 
   
      PrintWriter outfile = new PrintWriter(new FileWriter("scores.txt")); 
     
      outfile.println(one.toString()); 
      outfile.println(two.toString()); 
      outfile.println(myS.toString()); 
      outfile.close();
   }

   public void saveTwo() throws Exception
   { 
   
      PrintWriter outfile = new PrintWriter(new FileWriter("scores.txt")); 
     
      outfile.println(one.toString()); 
      outfile.println(myS.toString()); 
      outfile.println(two.toString()); 
      outfile.close();
   }
   
   public void saveOne() throws Exception
   { 
   
      PrintWriter outfile = new PrintWriter(new FileWriter("scores.txt")); 
     
      outfile.println(myS.toString()); 
      outfile.println(one.toString()); 
      outfile.println(two.toString()); 
      outfile.close();
   }
}