import java.util.ArrayList;

public class ArrayList_test {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("banana");
        fruits.add("strawberry");
        fruits.add("oranges");    
    
        fruits.remove("orange");

        for(int i = 0; i<fruits.size(); i++){
            System.out.println(fruits.get(i));

        }
    
    }
    
}
