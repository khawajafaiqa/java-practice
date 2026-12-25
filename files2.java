import java.io.*;
import java.util.Scanner;
class files2{
    public static void main(String[] args) {
        System.out.println("enter the value");
        Scanner sc =new Scanner(System.in);
        String filename=sc.nextLine();
        try{
            FileWriter fw =new FileWriter ("hello.txt");
         fw.write(filename);
            fw.close();
        }
        catch(IOException e){
            System.out.println("error");
        }
    
    }
}
