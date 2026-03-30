public class Door
{
private final String inscription;
private boolean locked;
private boolean closed;

public Door(String c)
{
this.inscription = c;
this.locked = true;
this.closed = true;
}

public boolean isClosed()
{
return closed;
}

public boolean isLocked()
{
return locked;
}


public void open()
{
if(!closed)
{
System.out.println("Door is already open");
}else if (locked){
System.out.println("Door is Locked! Cannot open!");
}else{
closed = false;
System.out.println("Door is now open!");
}
}


public void close()
{
if (closed)
{
System.out.println("Door is already closed!");
}else{
closed = true;
System.out.println("Door is now closed!");
}
}



public void lock()
{
if (locked)
{
System.out.println("Door is already locked!");
}else{
locked = true;
System.out.println("Door is now locked!");
}
}


public void unlock()
{
if (!locked)
{
System.out.println("Door is already unlocked!");
}else{
locked = false;
System.out.println("Door is now unlocked!");
}
}

public String getInscription()
{
return inscription;
}
}