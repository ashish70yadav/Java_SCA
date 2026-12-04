package Collections.Maps;

import javax.crypto.spec.PSource;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Example4 {
    static void main(String[] args) {
        Map<String,Double> shoppingcart = new TreeMap<>();
        shoppingcart.put("OnePlus 16", 40000.0);
        shoppingcart.put("Apple Iphone", 25000.0);
        shoppingcart.put("Smart TV", 50000.0);
        shoppingcart.put("Washing Machine", 60000.0);
        shoppingcart.put("Boat Eardrops", 6000.0);

        Collection<Double> itemprice = shoppingcart.values();
        double total = 0;
        for(Double price : itemprice){
            total+=price;
        }
        System.out.println("Total Bill Amount is : "+total);
    }
}
