import java.util.*;

public class CoinFlip 
{
public static void main(String[] arg) 
{
Random rng = new Random();
int flips = 100000;
double[] coinflip = new double[flips];
int row = 0;
int n = 0;
for(int i = 0; i < flips; ++i)
{
coinflip[i] = (int)rng.nextDouble(2);
System.out.println(coinflip[i]);
if(coinflip[i] == 1)
{
row++;
}
else {
if (row > 0)
{
++coinflip[row];
n = Math.max(n, row);
row = 0;
}
}
}

if (n > 0)
{
++coinflip[row];
n = Math.max(n, row);
}


System.out.println("The most amount of heads in a row " + n);

}
}