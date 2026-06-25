package CandO;


class Calc
{
    public int add(int n1, int n2, int n3)
    {
        return n1 + n2 + n3;
    }
    public int add(int n1, int n2)
    {
        return n1 + n2;
    }
    public double add(double n1, int n2)
    {
        return n1 + n2;
    }
}

public class Prac4   //method overloading
{
    static void main(String a[])
    {
        Calc f1 = new Calc();  //here f1 is a reference variable
        System.out.println(f1.add(4.5,3));

        new Calc().add(3.4,4);  //anonymous object

    }
}
