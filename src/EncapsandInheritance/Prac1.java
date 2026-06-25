package EncapsandInheritance;

class Human
{
    private int age;
    private String name;

    public Human()  //default constructor with access and class name
    {
        age = 12;
        name = "John";
    }

    public Human(int age, String name)   //parameterized constr
    {
        this.age = age;
        this.name = name;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
       this.age = age;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }
}
public class Prac1
{
    static void main(String a[])
    {
        Human obj = new Human(7, "Miksi");
//        obj.setAge(19);
//        obj.setName("Ayo");

        System.out.println(obj.getName()+ " " + obj.getAge());
    }
}
