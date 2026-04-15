import java.util.Iterator;
import java.util.LinkedList;

public class TestLinkedList {
    public static void main(String[] args) {

        LinkedList <Integer> list = new LinkedList <>();
    
        for (int i = 0; i < 5000000; i++) {
            list.add(i);
        }

        long waktuMulaiIterator = System.currentTimeMillis();

        Iterator<Integer> iteratorr = list.iterator();

        while (iteratorr.hasNext()) {
            iteratorr.next();
        }

        long waktuSelesaiIterator = System.currentTimeMillis();

        System.out.println("Waktu eksekusi Iterator: " + (waktuSelesaiIterator - waktuMulaiIterator) + " ms");


        long waktuMulaigetMethod = System.currentTimeMillis();

        int n = list.size();
        for (int i = 0; i < n; i++) {
            list.get(i);
        }

        long waktuSelesaigetMethod = System.currentTimeMillis();

        System.out.println("Waktu eksekusi get Method: " + (waktuSelesaigetMethod - waktuMulaigetMethod) + " ms");


    }
}