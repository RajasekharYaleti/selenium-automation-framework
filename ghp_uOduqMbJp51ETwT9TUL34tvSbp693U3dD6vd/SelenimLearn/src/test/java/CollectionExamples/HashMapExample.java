package CollectionExamples;

import java.util.*;

public class HashMapExample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 2);
        map.put("Cherry", 1);
        map.put("Banana", 3);
        
        System.out.println("HashMap: " + map);
        
        System.out.println("Value for key 'Apple': " + map.get("Apple"));
    }
}
