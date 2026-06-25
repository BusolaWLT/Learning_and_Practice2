package CandO; //I'm attempting to create a display speech for students with good grades. I dont know how to make the user give input

class Award  //this class is to award students
{
    public String speech(String n) //method for speech
    {
        System.out.println("This award goes to outstanding student: " +n);
        System.out.println("She has shown determination and grit in all her studies. Her results are as follows;");
        return n; //I don't know how to remove this without getting an error

    }

    public double GPA(double gm, double ge, double gs)  //method for GPA
    {
        float total= (float) (gm + ge+ gs)/3;
        System.out.println("A "+ gm+ " in Math, a "+ ge+ " in English and a "+ gs+ " in Science. Hence, her CGPA is "+ total+ "! Congratulations!!");
        return ge;  //same issue here
    }
}



public class Prac2  //more classes and objects
{
    static void main(String a[])
    {
        String name= "Oke Oluwabusolami Ayomikun";     //variables needed for code to run
        double grademath = 5;
        double gradeenglish = 4.1;
        double gradescience = 4.7;

        Award talk = new Award(); //creating objects
        Award score = new Award();

        String p1 = talk.speech(name);
        double p2 = score.GPA(grademath, gradeenglish, gradescience);

        System.out.println(p1 + p2);

    }
}
