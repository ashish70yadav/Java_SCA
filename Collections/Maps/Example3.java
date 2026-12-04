package Collections.Maps;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Example3 {
    static void main(String[] args) {
        Map<String,Double> shoppingcart = new TreeMap<>();
        shoppingcart.put("OnePlus 16", 40000.0);
        shoppingcart.put("Apple Iphone", 25000.0);
        shoppingcart.put("Smart TV", 50000.0);
        shoppingcart.put("Washing Machine", 60000.0);
        shoppingcart.put("Boat Eardrops", 6000.0);

        Set<String> itemName = shoppingcart.keySet();
        for (String item : itemName){
            System.out.println(item);
        }

    }
}
