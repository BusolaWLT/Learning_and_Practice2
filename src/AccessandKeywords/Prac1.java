package AccessandKeywords;  //final keyword

//final class Adder //this class cannot be extended
class Adder
{
    public final void present() //this method cannot be overidden
    {
        System.out.println("In Adder Present");
    }
    public void addition(int a, int b)
    {
        System.out.println(a+b);
    }
}


public class Prac1
{
    static void main()
    {
        final String myname = "Oluwabusolami";  //this is a constant and cannot be changed
        Adder obj = new Adder();
        obj.present();
        obj.addition(9,5);
    }
}
