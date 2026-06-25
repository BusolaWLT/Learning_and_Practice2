package String;

class Textbook
{
    String gradelevel;  //instance variable
    double cost;
    static String title;


    public Textbook()   //constructor with default values
    {
        gradelevel= "";
        cost= 200;
        System.out.println(6);
    }

    static
    {
        title = "Book";
        System.out.println(5);
    }


    public void show()  //instance method
    {
        System.out.println("You can get a " + gradelevel + " " + title + " for $" + cost);
    }
}
public class Prac5
{
    static void main(String a[]) throws ClassNotFoundException  //static variables
    {
        Class.forName("String.Textbook");
//        Textbook obj1 = new Textbook();
//        obj1.gradelevel = "Grade 11";
//        obj1.cost = 330;
//
//
//        Textbook obj2 = new Textbook();
//        obj2.gradelevel = "Grade 10";
//        obj2.cost = 370.50;
//
//
//
//
//
//        obj1.show();
//        obj2.show();

    }
}
