import java.io.*;

class read {
    public static void main(String[] args) {
        try {
            FileWriter fw= new FileWriter("abc.txt");
            fw.write("kashmir");
            fw.close();
        }
        catch(IOException e) {
            System.out.println("error");
        }
    }
}