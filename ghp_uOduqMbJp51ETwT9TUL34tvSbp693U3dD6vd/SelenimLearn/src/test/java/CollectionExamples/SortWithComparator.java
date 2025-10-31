package CollectionExamples;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortWithComparator {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("John");
        names.add("Alice");
        names.add("Bob");
        
        // Sort in reverse order using Comparator
        Collections.sort(names, (a, b) -> b.compareTo(a));
        
        System.out.println("Sorted names (reverse): " + names);
    }
}
