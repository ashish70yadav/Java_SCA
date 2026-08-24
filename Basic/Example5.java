// Wap to Accept Radius of a Circle from Command line argument and calculate and Print its area and Circumference .

package Basic;

// Solution 4

public class Example5 {
    public static void main(String[] args) {
        int r;
        r = Integer.parseInt(args[0]);
        System.out.println("Area = "+(3.14*r*r));
        System.out.println("Circumference = "+(2*3.14*r));
    }
}
