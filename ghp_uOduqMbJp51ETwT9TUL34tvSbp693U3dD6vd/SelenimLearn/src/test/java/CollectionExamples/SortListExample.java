package CollectionExamples;

import java.util.*;

public class SortListExample {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(20);
        
        Collections.sort(numbers);
        
        System.out.println("Sorted List: " + numbers);
    }
}
