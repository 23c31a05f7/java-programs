import java.util.Scanner;
public class Cgpa {
        public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Enter your Cgpa");
        float cgpa =sc1.nextFloat();
        if(cgpa>=7.5f)
        {
             System.out.println("Enter no of backlogs");
            float back =sc1.nextFloat();
            if(back<=2)
            {
                System.out.println("Enter your communication skills");
                float comm =sc1.nextFloat();
                
                if(comm>=60)
                {
                    System.out.println("Enter your coding number");
                    float coding =sc1.nextFloat();
                    if(coding>=2)
                    {
                        System.out.println("Eligible for placements");
                    }
                    else{
                        System.out.println("Improve your coding skills");
                    }
                }
                else{
                    System.out.println("improve your skills");
                }
            }
            else{
                System.out.println("sorry you have morethan 2 backlogs");
            }
        }
        else{
            System.out.println("Improve your cgpa");
        }
        sc1.close();

    }
    
}
