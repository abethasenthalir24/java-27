import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IteratorSetExample {

    public static void main(String[] args) {

       
        Set<String> names = new HashSet<>();

        
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");

        
        Iterator<String> iterator = names.iterator();

        System.out.println("Iterating through the Set:");

        
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);

            
            if (name.equals("Charlie")) {
                iterator.remove();  
            }
        }

        System.out.println("\nSet after removing 'Charlie':");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
