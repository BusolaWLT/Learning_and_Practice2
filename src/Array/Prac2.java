package Array;

public class Prac2
{
    static void main(String a[])  //enhanced for loop
    {
        int num[] = new int[4];
        num[0] = 4;
        num[1] = 5;
        num[2] = 6;
        num[3] = 7;


        for(int n : num)
        {
            System.out.println(n);
        }
    }
}
