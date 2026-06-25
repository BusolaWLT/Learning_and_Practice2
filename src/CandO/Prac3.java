package CandO;


public class Prac3    //practicing using methods with conditions the class Sales terminal is public
{
    static void main(String a[])
    {

        int payment = 500;
        System.out.println("Your payment of $"+ payment+ " was successful!");


        SalesTerminal obj = new SalesTerminal();
        obj.Message();
        String paid = obj.Purchase(payment);

        System.out.println(paid);



    }
}
