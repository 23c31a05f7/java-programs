public class FunArrayRev {
    public static int StarCount(String s){
        int sum = 0;
        for(int i =0;i<s.length();i++)
        {
            if(s.charAt(i)=='*')
            {
                sum++;
            }
        }
        return sum;
        
    
    }
    public static void main(String[] args) {
        String s = "b*isc*ll*ge";
        System.out.println("Sum of stars : "+ StarCount(s));
    }
}
