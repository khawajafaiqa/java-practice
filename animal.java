class animal{
    void eat(){
        System.out.println("animal eats");
    }
}
class dog extends animal{
    void barks(){
        System.out.println("dog barks");
    }
}
class Main{
    public static void main (String[]args){
    dog d=new dog();
    d.eat();
    d.barks();
}
}