package String;

public class Prac2
{
    static void main(String a[])  //trying multiple functions under string buffer
    {
        StringBuffer sb = new StringBuffer("Navin");
//        sb.append(" Reddy");  //adds str value to the end
//        String str = sb.toString(); //converts sb to a str value

//        sb.repeat(105,4); //repeats a char
//
//        String j = sb.substring(2); //takes a part of the string as a substring
//
       // sb.delete(0,2);  // deletes characters based on specified index (end -1)

//        sb.replace(0,2,"Kel");  //replace

        sb.reverse();  //reverses str
        System.out.println(sb);

    }
}
