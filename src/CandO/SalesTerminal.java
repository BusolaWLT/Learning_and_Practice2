package CandO;

public class SalesTerminal  //imported this to loops prac4
{
    public void Message()
    {
        System.out.println("Thank you for shopping with us! You've successfully purchased:");
    }

    int ans= 3;

    private void abeg(){}

    public String Purchase(int total)
    {
        if (total ==500)
            return "The solo 5-day stay at our hotel!";

        else if (total == 800)
            return "The duo 5-day stay at our hotel!";

        else if (total>= 1000)
            return "The group 5-day stay at our hotel!";

        else
            return "Sorry, your booking isn't displaying right now. Please contact our staff.";


    }
}
