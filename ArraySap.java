import java.util.*;
class ArraySap{
    public static void main(String[] args) {
        int[] arr={12,52,45,56,96,89,58,85};

        ArrayList<Integer>odd_lis = new ArrayList<Integer>();
        ArrayList<Integer>even_lis = new ArrayList<Integer>();

        for(int ele:arr)
        {
            if(ele%2==0)
            {
                even_lis.add(ele);
            }
            else{
                odd_lis.add(ele);
            }
        }
        System.out.println(even_lis);
        System.out.println(odd_lis);
    }
}
