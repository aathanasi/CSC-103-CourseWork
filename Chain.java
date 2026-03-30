public class Chain
{
private class Node
{
int data;
Node next;

public Node(int x)
{
data = x;
next = null;
}
}
Node first;

public Chain()
{
first = new Node(0);
for (int i = 1; i <= 4; i++)
{
Node p = new Node(i);
p.next = first;
first = p;
}
}

public void addToEnd(int x)
{
Node p = new Node(x);
Node q = first;
while (q.next != null)
{
q = q.next;
}
q.next = p;
}

public void printChain()
{
Node q = first;
while (q != null)
{
System.out.println(q.data);
q = q.next;
}
}

public static void main(String[] args)
{
Chain ch = new Chain();
ch.addToEnd(100);
ch.printChain();
}
}
