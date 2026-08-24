//   WAP to accept an int from Command line Args and check whether it is a positive
//   number or a negative number . Assume that the user will not input 0. 

package If_Else;

public class PositiveOrNot_1 {
    public static void main(String[] args) {
        int a;
        a = Integer.parseInt(args[0]);
        if (a < 0) {
            System.out.println("The Number you Input is Negatve : ");
        }
        if (a > 0) {
            System.out.println("The Number you input is Positive :");
        }

    }

}