import java.util.TreeSet;

public class TreeSetStringExample {
    public static void main(String[] args) {

        
        TreeSet<String> names = new TreeSet<>();

        
        names.add("Alice");
        names.add("Charlie");
        names.add("Bob");

        
        System.out.println("TreeSet: " + names);

        
        System.out.println("Contains 'Bob'? " + names.contains("Bob"));

       
        names.remove("Charlie");
        System.out.println("After removing Charlie: " + names);

        
        System.out.println("First: " + names.first());
        System.out.println("Last: " + names.last());

        
        System.out.println("Lower than 'Bob': " + names.lower("Bob"));
        System.out.println("Higher than 'Bob': " + names.higher("Bob"));
    }
}
