public class Fab1 {
    public static int fab(int n)
    {
        if(n==0 || n==1)
        {
            return n;
        }
        else{
            return fab(n-1)+fab(n-2);
        }

    }

    public static void Series(int n) {
        System.out.println(n);
        
        for(int i =0 ;i<=n;i++)
        {
            System.out.print((fab(i)+ ""));
        }
    }
    public static void main(String[] args) {
        int n=6;
        Series(n);
    }
    
}
