public class Student implements Comparable<Student>
{
   private String name; 
   private int coins;
   
   public Student()
   {
      coins = 0;
      name = " ";
   }
   
   public Student(String n, int c)
   {
      name = n; 
      coins = c; 
   }
   
   public int getCoins()
   { 
      return coins; 
   } 
   
   public String getName()
   { 
      return name; 
   } 
   
   public int compareTo(Student s)
   {
      if(coins < s.getCoins())
         return 1;
      if(coins > s.getCoins())
         return -1;
      return 0;
   }
   
   public String toString()
   {
      return name + " " + coins + " coins";
   }
   
}