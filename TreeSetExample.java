import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {

        
        TreeSet<Integer> numbers = new TreeSet<>();

        
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        numbers.add(40);

        
        System.out.println("TreeSet: " + numbers);

        
        System.out.println("Contains 20? " + numbers.contains(20));

        
        numbers.remove(30);
        System.out.println("After removing 30: " + numbers);

        
        System.out.println("First element: " + numbers.first());
        System.out.println("Last element: " + numbers.last());

        
        System.out.println("Element lower than 20: " + numbers.lower(20));
        System.out.println("Element higher than 20: " + numbers.higher(20));
    }
}

