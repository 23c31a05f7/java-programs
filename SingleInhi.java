class Elec
{
    public void turnOn(){
        System.out.println("Devices");
    }
}
class SmartPho extends Elec{
    public void takeSelfie(){
        System.out.println("Wow its new pic");
    }
}
class SingleInhi{
    public static void main(String[] args){

        SmartPho iphone = new SmartPho();
        iphone.turnOn();
        iphone.takeSelfie();

        Elec e1= new Elec();
        e1.turnOn();
    }
}