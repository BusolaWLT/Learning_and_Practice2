package Loops;

public class Prac3  //nested for loop
{
    static void main(String a[])
    {
        for(int d=1;d<=12;d++)
        {
            System.out.println("MONTH "+ d );

            for (int w = 1; w<5; w++)
            {
                System.out.println("Week "+ w);
            }
        }
    }

}
