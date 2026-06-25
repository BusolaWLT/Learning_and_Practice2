package CandO;


class calc   //create a class that contains methods
{
    public int add(int n1, int n2)  //a method contains instructions
    {
        int r = n1 + n2;
        System.out.println("The sum of these numbers is ");
        return r;
    }

    public int subtract(int n1, int n2)
    {
        int r = n1 - n2;
        System.out.println(n1+ " subtracted by "+ n2 + " is equal to");
        return r;
    }
}

public class Prac1
{
    static void main(String a[])
    {
        int num1= 4;
        int num2= 6;

        calc math = new calc(); //math is a reference variable and we've created an object

        int result= math.subtract(num1,num2);//we're referencing the add or subtract method

        System.out.println(result);
    }

}
