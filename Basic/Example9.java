// We Write Area , Circumference of circle Program using math class.

package Basic;

public class Example9 {
    public static void main(String[] args) {
    
        int radius ;
        radius = Integer.parseInt(args[0]);
        System.out.println("Area = "+Math.PI*Math.pow(radius, 2));
        System.out.println("Circumference = "+ 2*Math.PI*radius);
        
    }
}
