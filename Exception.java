import java.io.FileNotFoundException;
import java.io.FileReader;

class Exception{
    public static void main(String[]args){
        try {
          FileReader file = new FileReader("data.txt");
          System.out.println("File Opened"); 
        } 
        catch (FileNotFoundException e) {
            System.out.println("File Not Found!!");
        }
    }
}