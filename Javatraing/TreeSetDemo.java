import java.util.*;

class TreeSetDemo {
    public static void main(String[] args) {
        int arr[] = { 45, 23, 12, 14, 5 };
        TreeSet ts = new TreeSet();
        for (int i = 0; i < arr.length; i++) {
            ts.add(arr[i]);
        }
        System.out.println(ts);

    }
}