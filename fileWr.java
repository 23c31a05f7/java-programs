import java.io.*;
public class fileWr {
    public static void main(String[] args) {
        try{
            File file = new File("demo.txt");
            FileWriter writter = new FileWriter(file,true);
          
            writter.write("23c31a05f7");            

            writter.close();
            System.out.println("Data written successfully");
        }
        catch(IOException e){
            System.out.println("File does not exit");

        }
    }

    
}
