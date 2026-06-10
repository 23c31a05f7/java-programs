public class HandOfHanoi {
    public static void Hands(int n,char s,char a, char d)
    {
        if(n==0)
        {
            return;
        }
        else{
            Hands(n-1,s,a,d);
            System.out.println("disk "+n+" transform from "+s+" to "+d);
            Hands(n-1, a, s, d);
        }
    
    }

    public static void main(String[] args) {
        Hands(3, 'A', 'B', 'C');
    }
    
}
