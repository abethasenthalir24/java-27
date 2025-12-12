import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetMethodsExample {
    public static void main(String[] args) {

        
        LinkedHashSet<String> fruits = new LinkedHashSet<>();

        
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grapes");
        fruits.add("Apple"); 

        System.out.println("LinkedHashSet after add(): " + fruits);

        
        System.out.println("Contains 'Banana'? " + fruits.contains("Banana"));

        
        System.out.println("Size of LinkedHashSet: " + fruits.size());

        
        fruits.remove("Orange");
        System.out.println("After remove('Orange'): " + fruits);

        
        System.out.println("Is the LinkedHashSet empty? " + fruits.isEmpty());

        
        System.out.println("\nIterating using Iterator:");
        Iterator<String> itr = fruits.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        
        fruits.clear();
        System.out.println("\nAfter clear(): " + fruits);
        System.out.println("Is the LinkedHashSet empty now? " + fruits.isEmpty());
    }
}
