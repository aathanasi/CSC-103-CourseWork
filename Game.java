public class Game extends Item
{
private int ageLevel;

public Game(String title, double fee, int status, int ageLevel, String owner)
{
super(title, fee, status, owner);
this.ageLevel = ageLevel;
}

public String toString()
{
return super.toString() + ", Age Level: " + ageLevel;
}
}
