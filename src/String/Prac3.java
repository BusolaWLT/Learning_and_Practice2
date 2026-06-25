package String;

class Mobile
{
    static String brand;  //instance variable
    double price;
    String name;


    public void show()  //instance method
    {
        System.out.println("You can get a " + brand + " " + name + " for $" +price );
    }
}
public class Prac3
{
    static void main(String a[])  //static variables
    {
        Mobile obj1 = new Mobile();
        obj1.price = 330;
        obj1.name = "Gold Mini";

        Mobile obj2 = new Mobile();
        obj2.price = 370.50;
        obj2.name = "Gold Mini BTS edition";

        Mobile.brand = "Samsung"; //It's static so I can ref this variable directly with the class


        obj1.show();
        obj2.show();

    }
}
