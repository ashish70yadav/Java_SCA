// We Write Area , Circumference of circle Program using math class.

package Basic;

public class Example7 {
    public static void main(String[] args) {
        
        int radius ;
        radius = Integer.parseInt(args[0]);
        Double area ,circ;
        area = Math.PI*Math.pow(radius, 2);
        circ = 2*Math.PI*radius;
        System.out.println("Area = "+ area);
        System.out.println("Circumference = "+circ);
    }
    
}
