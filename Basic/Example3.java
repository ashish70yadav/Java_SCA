// Wap to Accept Radius of a Circle from Command line argument and calculate and Print its area and Circumference .


package Basic;

// Solution 2

public class Example3 {
     public static void main(String[] args) {
        int r;
        r = Integer.parseInt(args [0]);
        float a, c;
        a =(float)(3.14*r*r);
        c =(float) (2*3.14*r);
        System.out.println("Area = "+a);
        System.out.println("Circumference = "+c);
    }
    
}
