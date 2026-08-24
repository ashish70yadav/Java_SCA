
// Wap to Accept Radius of a Circle from Command line argument and calcula//te and Print its area and Circumference .


package Basic;

// Solution 3

public class Example4 {
    public static void main(String[] args) {
        int r;
        r = Integer.parseInt(args [0]);
        float a, c;
        a =3.14f*r*r;
        c =2*3.14f*r;
        System.out.println("Area = "+a);
        System.out.println("Circumference = "+c);
    }
}
