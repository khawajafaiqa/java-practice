class animals{
    void eat(){
        System.out.println("animal eats");
    }
}
class dog extends animals{
    void bark(){
        System.out.println("dog barks");
    }
}
class puppy extends dog{
    void play(){
        System.out.println("puppy plays");
    }
}
class Main{
    public static void main(String[] args) {
        puppy p =new puppy();
        p.eat();
        p.bark();
        p.play();
    }
}