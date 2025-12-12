import java.util.ArrayList;
import java.util.TreeSet;

public class TreeSetWithArrayList {
    public static void main(String[] args) {

        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(5);
        list.add(20);
        list.add(15);
        list.add(5);   

        
        System.out.println("ArrayList: " + list);

        
        TreeSet<Integer> treeSet = new TreeSet<>(list);

        
        System.out.println("TreeSet (sorted): " + treeSet);

        
        Integer smallest = treeSet.first();
        System.out.println("Smallest element: " + smallest);

        
        int value = 12;
        Integer higher = treeSet.higher(value);  
        System.out.println("Element higher than " + value + ": " + higher);
    }
}

