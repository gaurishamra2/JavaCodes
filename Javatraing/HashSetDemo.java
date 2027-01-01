import java.util.*;

class HashSetDemo {
    public static void main(String[] args) {

        String str = "kaashvi";

        char ch[] = str.toCharArray();

        String result = "";

        LinkedHashSet<String> l = new LinkedHashSet<String>();

        for (int i = 0; i < ch.length; i++) {
            l.add(String.valueOf(ch[i]));
        }

        Iterator<String> itr = l.iterator();

        while (itr.hasNext()) {
            result = itr.next();
            System.out.println(result);
        }

        System.out.println(l);
    }
}