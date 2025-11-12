/*
 * Activity 3.2.4
 */
import java.util.ArrayList;

public class HorseBarnRunner
{
  public static void main(String[] args)
  {
    HorseBarn barn = new HorseBarn();
    ArrayList<Horse> barnSpaces = barn.getSpaces();
    barnSpaces = barn.getSpaces();
    
    for (int i = 0; i < barnSpaces.size(); i++)
    {
      System.out.println(barnSpaces.get(i));
      //if (h.getName().equals("Patches"))
      //  barnSpaces.remove(h); error with the h variable 
    }
  }
} 