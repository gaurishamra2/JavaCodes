import java.util.*;

class HashMapDemo2 {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(100, "One");
        hm.put(200, "Two");
        hm.put(300, "Three");
       
        for(Map.Entry m :hm.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }
    }
}