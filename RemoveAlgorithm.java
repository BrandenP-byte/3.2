int numSpaces = barnSpaces.size();
for (int i = 0; i < barnSpaces.size(); i++)
{
  Horse h = barnSpaces.get(i);
  if (h.getName().equals("Patches"))
  {
    System.out.println("Bye bye " +  barnSpaces.remove(i));
  }
}