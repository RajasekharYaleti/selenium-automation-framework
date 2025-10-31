package CollectionExamples;

import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        
        System.out.println("ArrayList: " + list);
        
        list.remove("Banana");
        System.out.println("After removal: " + list);
        
        System.out.println("Contains 'Apple': " + list.contains("Apple"));
    }
}