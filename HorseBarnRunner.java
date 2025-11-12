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
      int numSpaces = barnSpaces.size();
      for (int d = 0; d < barnSpaces.size(); d++)
{
        Horse h = barnSpaces.get(d);
        if (h.getName().equals("Patches")) {

         System.out.println("Bye bye " + barnSpaces.remove(d));
}
        else if (h.getName().equals("Lady")) {
         System.out.println("Bye bye " + barnSpaces.remove(d));
  
        }
      }
    }
  }

