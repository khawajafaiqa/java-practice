import java.io.*;

class key {

    static void readFile() throws IOException {
        FileReader f = new FileReader("hello.txt");
        int ch;
        while((ch=f.read())!=-1){
            System.out.println((char)ch);
        }
        f.close();
    }

    public static void main(String[] args) {
        try {
            readFile();
        }
        catch(IOException e) {
            System.out.println("File error");
        }
    }
}