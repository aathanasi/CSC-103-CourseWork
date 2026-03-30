public class Add
{
public static int add(int a, int b) throws OverflowException, UnderflowException
{
int result = a + b;
if (a > 0 && b > 0 && result < 0)
{
throw new OverflowException("Overflow occurred when adding " + a + " and " + b);
}
if (a < 0 && b < 0 && result > 0)
{
throw new UnderflowException("Underflow occurred when adding " + a + " and " + b);
}
return result;
}
}