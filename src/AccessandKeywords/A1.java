package AccessandKeywords;


class Launch
{
    public void cde()
    {
        A1 obj2 = new A1();
        System.out.println(obj2.age); //I can access protected variable age within the same package
    }
}
public class A1
{
    public int marks = 6;

    protected double age = 16;
}



//Generally, keep classes public (so one class per file) there can't be two public classes in a file
// keep instance variables private
//public method, unless you want a variable or method to only to accessed from sub classes, use protected