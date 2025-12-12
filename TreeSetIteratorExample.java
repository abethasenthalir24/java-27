import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetIteratorExample {

    public static void main(String[] args) {

        Set<Integer> numbers = new TreeSet<>();

        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        Iterator<Integer> itr = numbers.iterator();

        System.out.println("Elements in TreeSet (sorted):");

        while (itr.hasNext()) {
            Integer n = itr.next();
            System.out.println(n);

            // Example: remove a number > 25
            if (n > 25) {
                itr.remove();
            }
        }

        System.out.println("\nTreeSet after removal:");
        System.out.println(numbers);
    }
}
