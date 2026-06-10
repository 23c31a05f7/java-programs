import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int sum=0;
        for(int i=n;i>0;i=i/10)
        {
            int rem = i%10;
            sum = sum + rem*rem*rem;

            
        }
        if(sum==n)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong number");
        sc.close();



    }
    
    
}
