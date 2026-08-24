package Basic;

public class Example1 {
    public static void main(String[] args) {
    double a, b, c ;
    a = Double.parseDouble(args[0]);
    b = Double.parseDouble(args[1]); 
    c= a+b;
    System.out.println("First number is "+a);
    System.out.println("Second number is "+b);
    System.out.println("Their sum is "+c);
  }
}
