package CandO;


class C
{
    public void show()
    {
        System.out.println("in C show");
    }
    public void config()
    {
        System.out.println("in C config");
    }
}

class D extends C
{
    public void show()   //this show constructor will override the other one
    {
        System.out.println("in D show");
    }
}
public class Prac6
{
    static void main()
    {
        D obj = new D();  //using D here means the code will first check D for desired constructor
        obj.show();
        obj.config();
    }
}
