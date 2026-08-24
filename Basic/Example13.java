// WAP to accept 3 integer from command line argument and assuming them to be p , r and t .
//  Calculate Simple  Interest

package Basic;

public class Example13 {
    public static void main(String[] args) {
        double p , r , t;
        p = Double.parseDouble(args [0]);
        r = Double.parseDouble(args [1]);
        t = Double.parseDouble(args [2]);
        double SI;
        SI = (p*r*t)/100;
        System.out.println("Simple Interest "+ SI);
    }
}
 