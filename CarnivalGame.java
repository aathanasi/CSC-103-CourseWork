import java.util.Random;
public class CarnivalGame
{
public static void main(String[]args)
{

int wins = 0;
for (int i = 0; i<100; i++){

int total = dieRoll(6) + dieRoll(20) + dieRoll(8) + dieRoll(4) + dieRoll(12);

if(total > 35 || total < 20) {
wins++;
}
}
System.out.println("Number of wins:" + wins);
}

public static int dieRoll(int x){
Random dom = new Random();
return dom.nextInt(x) + 1;
}


}