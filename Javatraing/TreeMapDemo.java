import java.util.*;

class TreeMapDemo {
    public static void main(String[] args) {
        // TODO code application logic here
        TreeMap tm = new TreeMap(new MyComparator());
        tm.put(100, "ZZZ");
        tm.put(103, "YYY");
        tm.put(101, "XXX");
        // tm.put(104, 106);
        System.out.println(tm);
    }

}

// For customizedsorting
class MyComparator implements Comparator {
    public int compare(Object obj1, Object obj2) {
        String s1 = obj1.toString();
        String s2 = obj2.toString();
        return s2.compareTo(s1);
    }
}