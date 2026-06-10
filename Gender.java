public class Gender {

    public static void main(String[] args)
     {
        int sum=0;
        int[] marks = {14,23,31,67,32,76};
        char gender='b';
        if(gender=='g')
        {
            for(int i=0;i<marks.length;i+=2)
            {
                sum = sum+marks[i];
            }
        }
        else{
            for(int i=1;i<marks.length;i+=2)
            {
                sum = sum+marks[i];
            }
        }
        System.out.println(sum);
    }
}
