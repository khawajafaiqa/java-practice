public class animal2 {
    void eat(){
        System.out.println("eating");
    }
    }
    class dog extends animal2{
        void bark(){
            System.out.println("dog barks");
        }
}
class cat extends animal2{
    void meow(){
        System.out.println("cat meow");
    }
}
class main{
    public static void main(String[]args){
        dog d=new dog();
    
        d.eat();
        d.bark();
cat c=new cat();
c.eat();
c.meow();

    }
}