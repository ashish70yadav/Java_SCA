package Revision;

public class Circle {
    private int radius;

    public void setRadius(int r){
        radius = r;
    }
    public void CalculateArea(){
        double area;
        area = Math.PI*Math.pow(radius,2);
        System.out.println("Area = "+ area );
    }
    public void CalculateCirc(){
        double circ ;
        circ = 2 * Math.PI*radius;
        System.out.println("Circumference = "+ circ);
    }
}
