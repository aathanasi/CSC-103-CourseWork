import java.util.Random;

public class Blackjack implements Playgame1
{
private int bet;
public Blackjack(int bet)
{
this.bet = bet;
}

public int getBet()
{
return bet;
}

public void play()
{
System.out.println("Playing BlackJack");
Random rand = new Random();
int result = rand.nextInt(2);
if (result == 1)
System.out.println("You win " + bet);
else
System.out.println("You lose " + bet);
}
}
