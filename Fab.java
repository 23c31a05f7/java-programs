public class Fab {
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
    public static void main(String[] args) {
        System.out.println(fab(6));
    }
    
}
