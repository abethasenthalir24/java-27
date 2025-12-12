import java.util.Iterator;
import java.util.TreeSet;

public class IteratorExample {
    public static void main(String[] args) {

        
        TreeSet<Integer> set = new TreeSet<>();

        
        set.add(5);
        set.add(10);
        set.add(15);
        set.add(20);
        set.add(25);

        int x = 15; 
        int y = 20; 

       
        Iterator<Integer> itr = set.iterator();

        System.out.println("Values less than x (" + x + "):");
        while (itr.hasNext()) {
            int val = itr.next();
            if (val < x) {
                System.out.println(val);
            }
        }

        
        itr = set.iterator();

        System.out.println("\nValues greater than y (" + y + "):");
        while (itr.hasNext()) {
            int val = itr.next();
            if (val > y) {
                System.out.println(val);
            }
        }
    }
}

