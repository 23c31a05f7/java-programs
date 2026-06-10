public class SumOfEven {
    public static int sumOfEven(int num[]){
        int sum = 0;
        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0) {
                sum += num[i];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int num[] = {4,9,12,35,22,14};
        System.out.println("The even Sum is : "+sumOfEven(num));
    }
}