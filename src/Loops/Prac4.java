package Loops;

import CandO.SalesTerminal;  //we can use classes from different packages this way
// import CandO.*   this imports all files from that package
// import CandO.secondarypackage.randomclass   assuming there's a package within CandO, we use this syntax to access classes within it

public class Prac4   //nested for loop
{
    static void main(String a[])
    {
        String Stuname = "Busola";

        for (;Stuname == "Busola";)
        {

            System.out.println("The student "+Stuname+" has been marked present and awarded 10 points.");
            Stuname="Completed";

        }
        System.out.println(Stuname);

        SalesTerminal newobj = new SalesTerminal();  //created object

        newobj.Message(); //

        String response = newobj.Purchase(700);
        System.out.println(response);

    }

}
