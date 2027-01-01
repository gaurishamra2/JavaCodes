import java.util.*;
public class StackDemo1 {
    public static void main(String[] args){
        Stack<String> s= new Stack<String>();
        s.push("Raj");
        s.push("Manoj");
        System.out.println(s);
        System.out.println(s.search("Manog"));
        System.out.println(s.size());
        System.out.println(s.peek());
        s.pop();
        System.out.println(s);
        System.out.println(s.isEmpty());
        s.clear();
        System.out.println(s.isEmpty());


    }
    
}
