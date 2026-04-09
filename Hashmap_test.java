import java.util.HashMap;

public class Hashmap_test {
    public static void main(String[] args) {
        // Create a HashMap: HashMap<KeyType, ValueType>
        HashMap<String, Integer> map = new HashMap<>();
        HashMap<String, Float> newMap = new HashMap<>();

        // Add elements using put()
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Grapes", 3);

        // Access elements using get()
        int price = map.get("Apple"); // Returns 10
        price = map.get("Grapes");

        // Check if a key exists
        boolean hasGrapes = map.containsKey("Oranges"); // Returns false

        // Remove an element
        map.remove("Banana");

        // Iterate through the map
        for (String key : map.keySet()) {
            System.out.println(key + ": " + map.get(key));
        }
    }
}