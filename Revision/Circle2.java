package Revision;

public class Circle2 {
    private int radius ;

    public void SetRadius2(int r){
        radius = r;
    }

    public double CalculateArea(){
        double area;
        area = Math.PI*Math.pow(radius, 2);
        return area;
    }

    public double CalculateCirc(){
        double circ;
        circ = 2* Math.PI*radius;
        return circ;
    }
}
