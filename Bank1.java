
abstract class Bank
{
    abstract public void loan(float perc);

    public void netBanking()
    {
        System.out.println("yes  net banking is avaiable");
    }
}

class HDFC extends Bank
{
    public void loan(float perc)
    {
        System.out.println("HDFC gives loan on "+perc+"dv");
    }
}
class SBI extends Bank
{
    public void loan(float perc)
    {
        System.out.println("SBi gives loan on "+perc+"dv");
    }
}
class Bank1
{
    public static void main(String args[]) {
        HDFC hobj = new HDFC();
        hobj.loan(6.45f);


        SBI sobj = new SBI();
        sobj.loan(13.5f);
        sobj.netBanking();
    }
}