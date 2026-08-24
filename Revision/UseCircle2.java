package Revision;

import java.util.Scanner;

public class UseCircle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Radius ");
        int rad  = sc.nextInt();

        Circle2 c  =new Circle2();
        c.SetRadius2(rad);
        System.out.println("Area = "+ c.CalculateArea());
        System.out.println("Circumference = "+ c.CalculateCirc());
    }
}
