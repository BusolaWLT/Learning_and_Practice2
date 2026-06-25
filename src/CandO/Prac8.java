package CandO;
//runtime polymorphism- the object created is decided at runtime
class H
{
    public void show()
    {
        System.out.println("In H show");
    }
}

class I extends H
{
    public void show()
    {
        System.out.println("In I show");
    }
}

class J extends I
{
    public void show()
    {
        System.out.println("In J show");
    }
}
public class Prac8
{
    static void main()
    {
        H obj = new H();  //the type of the ref variable can be the parent, while the object is the child
        obj.show();

        obj = new I();
        obj.show();

        obj = new J();
        obj.show();
    }
}
