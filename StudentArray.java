import java.io.File; 
import java.util.Scanner; 
import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class StudentArray { 

   Student [] arr;
   int size; 
 
   public StudentArray(String filename) throws Exception
   {
   
      Scanner infile = new Scanner(new File(filename)); 
      
      size = 3; 
      
      arr = new Student[size]; 
      
      for(int i=0; i<size; i++)
      {
         String[] temp = infile.nextLine().strip().split(" ");
         String name = temp[0];
         int coins = Integer.parseInt(temp[1]); 
         arr[i] = new Student(name, coins); 
      } 
      
   }
   
   public void sortMe()
   { 
      Arrays.sort(arr);
   } 
   
   public Student[] getArray() 
   { 
      return arr; 
   } 
   
   public String toString()
   {
      return Arrays.toString(arr);
   }
   
}
   
 
