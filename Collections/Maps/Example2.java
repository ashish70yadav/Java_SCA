package Collections.Maps;

import java.util.Map;
import java.util.TreeMap;

public class Example2 {
    static void main(String[] args) {
        Map<String,Double> shoppingcart = new TreeMap<>();
        System.out.println(shoppingcart.put("Laptop", 40000.0));
        System.out.println(shoppingcart.put("Mobile", 25000.0));
        System.out.println(shoppingcart.put("Smart TV", 50000.0));
        System.out.println(shoppingcart.put("Laptop", 60000.0));
        System.out.println("Total Iteam: "+shoppingcart.size());

    }
}



