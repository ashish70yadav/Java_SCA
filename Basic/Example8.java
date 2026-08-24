// We Write Area , Circumference of circle Program using math class.

package Basic;

public class Example8 {
    public static void main(String[] args) {
        
        int radius ;
        radius = Integer.parseInt(args[0]);
        float area ,circ;
        area =(float) (Math.PI*Math.pow(radius, 2));
        circ = (float)(2*Math.PI*radius);
        System.out.println("Area = "+ area);
        System.out.println("Circumference = "+circ);
    }
    
}
