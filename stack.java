import java.util.*;
class stack{
    public static void main(String[] args) {
        Stack<String> b = new Stack<>();
    b.push("today");
    b.push("tomorrow");
    b.push("yesterday");
    System.out.println(b);
    System.out.println(b.get(0));
    System.out.println(b.get(0));
    System.out.println(b.get(1));
    System.out.println(b.get(2));
    System.out.println(b.pop());
    System.out.println(b.peek());
    System.out.println(b.size());}}