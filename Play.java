import java.util.*;

public class Play {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Temparature");
        String temp = sc.next();

        if(temp.equals("high"))
        {
            System.out.println("Playing is not possible");
        }
        else if(temp.equals("med"))
        {
           
            System.out.println("It is cloudy or not");
            boolean cloudy = sc.nextBoolean();
            if(cloudy==true)
            {
                System.out.println("Can play");
            }
            else
            {
                System.out.println("Can play");
            }
    
        }
        else if(temp.equals("low"))
         {
            boolean rainy = sc.nextBoolean();
            System.out.println("rainy or not");
            if(rainy==true)
            {
                System.out.println("Cant play");
            }
        else
            {
                System.out.println("can play");
            }
         } 
         sc.close();
    }
    
}
