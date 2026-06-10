public class ArrayGreather {
    public static void main(String[] args) 
    {
        int arr[] = {12,15,80,5,6};
        int max = arr[0];
        for(int i=1; i<arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        System.out.println("Greatest element in the array is: " + max);
    }
}