class AtmDetails
{
    String card_ty = "Debit";
    public  int pin1=4568;
        int cardno = 456123;
        int amount = 456987;

        public void setpin(int newpin){
            this.pin1=newpin;
            System.out.println("pin changed successfull");
        }
        public int getpin(){
            return this.pin1;
        }
}
class Encap{

    public static void main(String[] args) {
        AtmDetails sbi = new AtmDetails();
        System.out.println((sbi.getpin()));
        sbi.setpin(1010);
        System.out.println(sbi.getpin());
        

    }
}
