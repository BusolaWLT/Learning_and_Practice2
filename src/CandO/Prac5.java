package CandO;


class A
{
    public A()
    {

        System.out.println("in A");
    }

    public A(int n)
    {

        System.out.println("in A int");
    }

}

class B extends A
{
    public  B()  //constructor
    {
        super();  //putting a value calls A int
        System.out.println("in B");
    }

    public B(int n) //parameterized constr...takes values
    {
//        super(n);  //calls a parameterized super constructor
        this(); //executes a constructor in the same class
        System.out.println("in B int");
    }

}
public class Prac5
{
    static void main()
    {
        B obj = new B(7);  //object instantiated will call constructor
    }
}
