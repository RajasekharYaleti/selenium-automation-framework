package CollectionExamples;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

	public static void main(String[] args) {
		Map<String, Integer> map = new TreeMap<>();
		map.put("Benz", 1);
		map.put("Audi", 3);
		map.put("Ferrari", 2);     // out put will come alphabetically
		
		System.out.println("TreeMap: "+ map);
		
		System.out.println("map (Sorted by key): "+ map);

	}

}
