// WAP to Accept 3 integers from Command line Arguments and print their Sum and average

package Basic;

public class Example12 {
    public static void main(String[] args) {
        int a , b , c;
        a = Integer.parseInt(args [0]);
        b = Integer.parseInt(args [1]);
        c = Integer.parseInt(args [2]);
        int sum = a + b + c ;
        double avg = sum / 3 ;
        System.out.println("Their Sum is "+ sum);
        System.out.println("Average is "+ avg);
    }
}
