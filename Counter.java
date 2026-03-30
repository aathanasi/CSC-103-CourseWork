public class Counter
{
private int c;
public Counter()
{
c = 0;
}

public Counter(int n)
{
if (n < 0)
{
throw new IllegalArgumentException("Cannot be negative");
}

c = n;
}

public void add()
{
c++;
}

public void reset()
{
c = 0;
}

public int getValue()
{
return c;
}
}