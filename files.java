import java.io.*;
public class files {
    public static void main(String[] args) {
        {
            try{
            FileWriter fw= new FileWriter("hello.txt");
            fw.write("kashmir university");
            fw.write("north campus");
            fw.close();}
            catch(IOException e){
            System.out.println("error");
        }
    }
    

    }
}