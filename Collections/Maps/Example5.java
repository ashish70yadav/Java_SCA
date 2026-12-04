package Collections.Maps;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Example5 {
    static void main(String[] args) {
        Map<String,Double> shoppingcart = new TreeMap<>();
        shoppingcart.put("OnePlus 16", 40000.0);
        shoppingcart.put("Apple Iphone", 25000.0);
        shoppingcart.put("Smart TV", 50000.0);
        shoppingcart.put("Washing Machine", 60000.0);
        shoppingcart.put("Boat Eardrops", 6000.0);

        Set<Map.Entry<String,Double>> items = shoppingcart.entrySet();
        for(Map.Entry<String,Double> e:items){
            System.out.println("Item Name: "+e.getKey()+" ,Item Price: "+e.getValue());
        }
    }
}
