1)

MyInterface.java

import java.rmi.*;

public interface MyInterface extends Remote
{
    public String sayHello() throws RemoteException;
}

2)MyRemoteClass.java

import java.rmi.*;
import java.rmi.server.*;

public class MyRemoteClass extends UnicastRemoteObject implements MyInterface
{
    public MyRemoteClass() throws RemoteException
    {
        super();
    }

    public String sayHello() throws RemoteException
    {
        return "Hello Client, Welcome to RMI";
    }
}

3)MyServer.java

import java.rmi.*;
import java.rmi.registry.*;

public class MyServer
{
    public static void main(String args[])
    {
        try
        {
            MyRemoteClass obj = new MyRemoteClass();

            LocateRegistry.createRegistry(1099);

            Naming.rebind("rmi://localhost/MyRemoteClass", obj);

            System.out.println("Server Started...");
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

4)MyClient.java

import java.rmi.*;

public class MyClient {
    public static void main(String args[]) {
        try {
            MyInterface obj = (MyInterface) Naming.lookup("rmi://localhost/MyRemoteClass");

            String message = obj.sayHello();

            System.out.println(message);
        }

        catch (Exception e) {
            System.out.println(e);
        }
    }
}

1)

run process

1)java 8

1)javac*.java

2)
rmic AddServerImpl

3)rmiregistry

4)
java AddServer

5)
java AddClient localhost 8 9

2)java 17

2)java17

1)javac*.java

2)rmiregistry

3)java AddServer

4)
java AddClient localhost 8
9