import java.lang.Math;
public class Bin2Dec
{
    public static int BinDec(int n)
    {
        int sum=0, e=0;
        int rem=0;
        int val;
        while(n>0)
        {
            rem=n%10;
            val = rem*(int)Math.pow(2, e);
            sum+=val;
            e++;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(BinDec(1011));
    }
}
