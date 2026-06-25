package Array;

class Student
{
    int rollno;
    String name;
    int marks;
}


public class Prac1   //practicing arrays
{
    static void main(String a[])
    {
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Naveen";
        s1.marks = 20;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Mikun";
        s2.marks = 18;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "Nuya";
        s3.marks = 15;


        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

//        for(int i=0;i< students.length;i++)   This is  regular for loop
//        {
//            System.out.println(students[i].name + ": " + students[i].marks);
//        }

        for(Student stud: students)  //enhanced for
        {
            System.out.println(stud.name + stud.rollno + stud.marks);
        }


    }
}
