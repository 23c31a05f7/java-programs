import java.util.*;
 class Marks1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks");
        int marks = sc.nextInt();
        if(marks>=91)
        {
            System.out.println("Grade O"); }
            else if(marks>=81 && marks<=90)
            {
                System.out.println("Grade A+");
            }
            else if(marks>=71 && marks<=80)
            {
                System.out.println("Grade A");
            }
            else if(marks>=61 && marks<=70)
            {
                System.out.println("Grade B+");
            }
            else if(marks>=51 && marks<=60)
            {
                System.out.println("Grade B");
            }
            else
            {
                System.out.println(" Fail");
            }
            sc.close();
        }
        
    }
