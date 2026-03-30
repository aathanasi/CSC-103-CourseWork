import java.util.*;

public class AddingBigInts
{
public String add(String num1, String num2)
{
Stack<Integer> s1 = new Stack<>();
Stack<Integer> s2 = new Stack<>();
Stack<Integer> result = new Stack<>();

for (char ch : num1.toCharArray())
s1.push(ch - '0');
for (char ch : num2.toCharArray())
s2.push(ch - '0');

int carry = 0;
while (!s1.isEmpty() || !s2.isEmpty()) {
int digit1 = s1.isEmpty() ? 0 : s1.pop();
int digit2 = s2.isEmpty() ? 0 : s2.pop();
int sum = digit1 + digit2 + carry;
result.push(sum % 10);
carry = sum / 10;
}

if (carry > 0)
result.push(carry);

StringBuilder sb = new StringBuilder();
while (!result.isEmpty())
sb.append(result.pop());

return sb.toString();
}
}
