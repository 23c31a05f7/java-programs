public class PasswordVer {
    public static void main(String[] args) {
        String s ="Bits@8924";
        int len = s.length();

        for(int i=0;i<len;i++){
            if(s.length()<7){
                if(s.contains("@") || s.contains("#") || s.contains("$") || s.contains("%") || s.contains("&") || s.contains("*")){
                    if(s.charAt(i)>=65 && s.charAt(i)<=90){
                         if(s.charAt(i)>=97 && s.charAt(i)<=122) {
                             if(s.charAt(i)>=48 && s.charAt(i)<=57){
                                 System.out.println("Password is valid");
                             }
                             else{
                                 System.out.println("Password must contain at least one digit");
                             }



                            }
                        }
                    }
                }
            
            }
        }
    }
       

            
            
        