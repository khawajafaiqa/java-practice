import java.io.*;
public class file {
    public static void main(String[] args) {
        try{
            FileWriter fw =new FileWriter("student.txt");
            fw.write("kashmir university");
            fw.write("\n hello java");
            fw.close();
        }
        catch(IOException e){
        System.out.println("error");
    }
    }
    
}
