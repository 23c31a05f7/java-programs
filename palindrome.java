public class palindrome {
    public static void main(String [] args)
    {
        String s = "malayalam";
        int len = s.length();
        String res=""  ;
        for(int i=len-1;i>=0;i--)
        {
            System.out.print(s.charAt(i));
            res = res + s.charAt(i);
        }
            if(res.equals(s))
                {
                System.out.println("It is a palindrome");
            }
            else{
                System.out.println("it is not a palindrome");
            }
            
    }
    
}
