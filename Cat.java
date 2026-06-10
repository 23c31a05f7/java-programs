
    public class Cat {
    public static void main(String[] args) {
        int A=12,C=5,B=3;

        int res_a=Math.abs(A-C);
        int res_b=Math.abs(B-C);

        if(res_a>res_b)
        {
            System.out.println("Cat A catches the mouse" );
        }
        else if(res_b<res_a)
        {
            System.out.println("Cat B catches the mouse");
        }
        else
        {
            System.out.println("Mouse will escape");
        }

    }
    
}
