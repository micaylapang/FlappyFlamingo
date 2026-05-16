import javax.swing.*;
import java.awt.*;

public interface MovingCoin { 
public void invisible(); 
public void restore(); 
public void spin(); 
public boolean collectsCoin(Flamingo f); 
public int getX(); 
public int getVal(); 
} 
