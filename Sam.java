public class Sam {
    public static void main(String[] args) {
        int A=5,S=7,T=17,B=23;
        int[] Apples={5,6,-2,12};
        int[] Oranges={-9,-7,8,2};

        int acount=0,ocount=0;
        for(int i=0;i<Apples.length;i++)
        {
            if(A+Apples[i]>=S && A+Apples[i]<=T)
            {
                acount++;
            }
        }
        for(int i=0;i<Oranges.length;i++)
        {
            if(B+Oranges[i]>=S && B+Oranges[i]<=T)
            {
                ocount++;
            }
            

        }
        System.out.println("Apples : "+acount);
        System.out.println("Orange : "+ocount);
    }
    
}
