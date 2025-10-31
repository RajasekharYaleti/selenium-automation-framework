package CollectionExamples;

import java.util.concurrent.CopyOnWriteArrayList;  //Concurrent Collections

public class CopyOnWriteArrayListExample {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("One");
        list.add("Two");
        list.add("Three");
        
        for (String s : list) {
            System.out.println(s);
        }
        
        list.add("Four");
        System.out.println("Updated list: " + list);
    }
}