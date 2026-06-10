import java.io.*;
public class FileOper {
    public static void main(String[] args) {
        File file = new File("demo.txt");
        try{
            if(file.createNewFile()){
                System.out.println("File created successfully");
            }
            else{
                System.out.println("file is already exit");
            }
        }
        catch(IOException e){
            System.out.println("issue in creating file");
        }
        





    }
    
}
