package EncapsandInheritance;


class Calc
{
    public int add(int n1, int n2)
    {
        return n1 + n2;
    }

    public int subtract(int n1, int n2)
    {
        return n1 - n2;
    }
}
// created AdvCalc class in separate window
public class IPrac1
{
    static void main()
    {
        VeryAdvCalc obj = new VeryAdvCalc();
        int r1 = obj.add(5,4);
        int r2 = obj.subtract(9,3);
        int r3 = obj.multi(5,6);
        int r4 = obj.div(8,2);
        double r5 = obj.power(4,2);

        System.out.println(r1 + " , " + r2 + " , " + r3 + " , " + r4 + " , " + r5);
    }
}
