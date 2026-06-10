 class EmpData {
    int id = 213432423;
    String name = "Keerthi";
    float salary = 65623.56f;
    String email = "keerthi@123gmail.com";
    String role = "Dev";

    public static void display(){
        System.out.println("Name is :");
    }
    
}
class Emp{
    public static void main(String[] args) {
        EmpData e1 = new EmpData();
        System.out.println(e1.name);
    }
}
