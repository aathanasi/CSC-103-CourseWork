import java.util.Random;
public class Die
{
private int sides;
private int roll;

public Die()
{
this.sides = 6;
this.roll = 0;
}

public Die(int sides)
{
if (sides < 1)
{
throw new IllegalArgumentException("Die needs 1 side");
}
this.sides = sides;
this.roll = 0;
}

public int getSides()
{
return this.sides;
}


public void setSides(int sides)
{
if(sides < 1)
{
throw new IllegalArgumentException("Die needs 1 side");
}
this.sides = sides;
this.roll = 0;
}

public int roll()
{
Random rng = new Random();
roll++;
return rng.nextInt(sides) + 1;
}

public int getRoll()
{
return this.roll;
}
}