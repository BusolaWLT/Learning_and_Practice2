package CandO;

import AccessandKeywords.*;

class C2 extends A1  //A1 is from package Access
{
    public void cde()
    {
        System.out.println(age);  //protected variable can be accessed from sub class in a different package
    }
}
public class Prac7
{
     static void main()
    {
        A1 obj = new A1(); //I can access A1 cuz it's public
        System.out.println(obj.marks); //can access this object cuz it's public
//        System.out.println(obj.age);  // can't access protected variable from different package except...

        SalesTerminal obj1 = new SalesTerminal();
        System.out.println(obj1.ans);  //ans is default, but they're in the same package
//        System.out.println(obj1.abeg); //abeg is private, so it can only be accessed within Sales Terminal package
    }
}
