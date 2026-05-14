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