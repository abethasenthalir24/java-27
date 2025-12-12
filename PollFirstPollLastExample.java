import java.util.TreeSet;

public class PollFirstPollLastExample {
    public static void main(String[] args) {

        
        TreeSet<Integer> set = new TreeSet<>();
        set.add(12);
        set.add(15);
        set.add(45);
        set.add(64);
        set.add(68);

        System.out.println("Original TreeSet: " + set);

        
        System.out.println("\nPolling FIRST elements:");
        TreeSet<Integer> setFirst = new TreeSet<>(set);  
        
        for (int i = 0; i < set.size(); i++) {
            Integer removed = setFirst.pollFirst();  
            if (removed == null) break;
            System.out.println("Removed (first): " + removed);
        }

        
        System.out.println("\nPolling LAST elements:");
        TreeSet<Integer> setLast = new TreeSet<>(set); 

        for (int i = 0; i < set.size(); i++) {
            Integer removed = setLast.pollLast();  
            if (removed == null) break;
            System.out.println("Removed (last): " + removed);
        }
    }
}

