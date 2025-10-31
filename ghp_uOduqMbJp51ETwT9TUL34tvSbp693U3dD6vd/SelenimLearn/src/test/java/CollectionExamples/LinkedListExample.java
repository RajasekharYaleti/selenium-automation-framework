package CollectionExamples;

import java.util.*;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Cat");
        linkedList.add("Dog");
        linkedList.add("Elephant");
        
        System.out.println("LinkedList: " + linkedList);
        
        linkedList.addFirst("Zebra");
        linkedList.addLast("Lion");
        
        System.out.println("After adding elements: " + linkedList);
    }
}