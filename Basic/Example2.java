// Wap to Accept Radius of a Circle from Command line argument and calculate and Print its area and Circumference .

package Basic;

// Solution 1

public class Example2 {
    public static void main(String[] args) {
        int r;
        r = Integer.parseInt(args [0]);
        double a, c;
        a = 3.14*r*r;
        c = 2*3.14*r;
        System.out.println("Area = "+a);
        System.out.println("Circumference = "+c);
    }
}

