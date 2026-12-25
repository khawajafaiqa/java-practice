public class animal23{
    String name="animal23";
}
class dog extends animal23{
    void show(){
        System.out.println(super.name);
    
    }
}
class Main{
    public static void main(String[] args) {
        dog d=new dog();
        d.show();
    }
}