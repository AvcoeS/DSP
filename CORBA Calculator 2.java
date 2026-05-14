1) CalculatorClient.java


import CalculatorModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

class CalculatorClient
{
    public static void main(String args[])
    {
        try
        {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
            orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
            NamingContextExtHelper.narrow(objRef);

            Calculator calc =
            CalculatorHelper.narrow(
            ncRef.resolve_str("Calculator"));

            int result = calc.add(10, 20);

            System.out.println(
            "Addition = " + result);
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}




2) CalculatorImpl.java

import CalculatorModule.*;

class CalculatorImpl extends CalculatorPOA
{
    public int add(int a, int b)
    {
        return a + b;
    }
}




3)CalculatorModule.idl.java



module CalculatorModule
{
    interface Calculator
    {
        long add(in long a, in long b);
    };
};



4) calculatorServer.java


import CalculatorModule.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;

class CalculatorServer
{
    public static void main(String args[])
    {
        try
        {
            ORB orb = ORB.init(args, null);

            POA rootpoa =
            POAHelper.narrow(
            orb.resolve_initial_references("RootPOA"));

            rootpoa.the_POAManager().activate();

            CalculatorImpl calcImpl =
            new CalculatorImpl();

            org.omg.CORBA.Object ref =
            rootpoa.servant_to_reference(calcImpl);

            Calculator href =
            CalculatorHelper.narrow(ref);

            org.omg.CORBA.Object objRef =
            orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
            NamingContextExtHelper.narrow(objRef);

            NameComponent path[] =
            ncRef.to_name("Calculator");

            ncRef.rebind(path, href);

            System.out.println(
            "Calculator Server Started...");

            orb.run();
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}





1) Run

java 8

1) idlj -fall CalculatorModule.idl

2)javac *.java CalculatorModule/*.java


3)orbd -ORBInitialPort 1050


4)java CalculatorServer -ORBInitialPort 1050


5)java CalculatorClient -ORBInitialPort 1050