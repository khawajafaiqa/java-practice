import java.util.*;
class test{
    public static void main(String args[]){
        ArrayList <String> a= new ArrayList<>();
        a.add("campus");
        a.add("university");
        a.add("kashmir");
        System.out.println (a);
        System.out.println(a.get(0));
        System.out.println(a.get(1));
        System.out.println(a.get(2));
        System.out.println(a.remove(0));
        System.out.println(a.remove("kashmir"));
    }
}
