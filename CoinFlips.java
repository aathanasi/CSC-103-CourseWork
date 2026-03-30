import java.util.Scanner;
import java.util.Random;

public class CoinFlips
{
public static void main(String[] arg)
{
Scanner kb = new Scanner(System.in);


System.out.println("Please enter an ammount of flips");
int n = kb.nextInt();


int currentHeads = 0;
int longestHeads = 0;

for (int i = 0; i < n; i++) {
int flip = (int) (Math.random() * 2); 

System.out.println(flip);

if (flip == 0) 
{
currentHeads++;
if 
(currentHeads > longestHeads) 
{
longestHeads = currentHeads;
}
} else {
currentHeads = 0;
}
}

System.out.println(longestHeads);

}
}
