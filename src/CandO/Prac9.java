package CandO;

import java.util.Objects;

class Laptop
{
     String model;
     int price;

    //     public boolean equals(Laptop that)
//     {
//         if(this.model.equals(that.model) && this.price == that.price)
//             return true;
//         else
//             return false;
//     }


    @Override
    public String toString() {
        return "Laptop{" + "model='" + model + '\'' + ", price=" + price + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Laptop laptop = (Laptop) o;
        return price == laptop.price && Objects.equals(model, laptop.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, price);
    }
}
public class Prac9
{
    static void main()
    {
        Laptop obj1 = new Laptop();
        obj1.model= "Lenovo Cherry";
        obj1.price= 1200;

        Laptop obj2 = new Laptop();
        obj2.model= "Lenovo Cherry";
        obj2.price= 1200;

        boolean result = obj1.equals(obj2);

        System.out.println(result);

        System.out.println(obj1.toString());
        //same thing as
        //sout(obj1);

    }

}
