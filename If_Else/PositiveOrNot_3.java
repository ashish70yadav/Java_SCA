//   WAP to accept an int from Command line Args and check whether it is a positive
//   number or a negative number or Zero . 

package If_Else;

public class PositiveOrNot_3 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        if(a<0) System.out.println("The Number you Input is Negative ");
        else if (a>0) System.out.println("The Number you Input is Positive ");
        else System.out.println("The Number you Input is Zero");
    }

}
