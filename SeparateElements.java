import java.util.Set;
import java.util.TreeSet;

public class SeparateElements {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        
        set.add(12);
        set.add(15);
        set.add(45);
        set.add(64);
        set.add(68);

        int x = 45;

        
        Set<Integer> smallerSet = new TreeSet<>();
        Set<Integer> largerSet  = new TreeSet<>();

        
        for (Integer num : set) {
            if (num < x) {
                smallerSet.add(num);
            }
        }

        
        for (Integer num : set) {
            if (num > x) {
                largerSet.add(num);
            }
        }

        
        System.out.println("Original Set      : " + set);
        System.out.println("Smaller than " + x + " : " + smallerSet);
        System.out.println("Larger than " + x + "  : " + largerSet);
    }
}

