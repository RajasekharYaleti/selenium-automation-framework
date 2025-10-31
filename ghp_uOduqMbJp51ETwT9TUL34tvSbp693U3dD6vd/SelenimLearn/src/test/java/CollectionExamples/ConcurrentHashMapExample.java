package CollectionExamples;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        System.out.println("ConcurrentHashMap: " + map);
        
        map.putIfAbsent("Four", 4);
        System.out.println("After putIfAbsent: " + map);
    }
}