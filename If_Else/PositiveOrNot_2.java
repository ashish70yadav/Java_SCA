//   WAP to accept an int from Command line Args and check whether it is a positive
//   number or a negative number . Assume that the user will not input 0. 

package If_Else;

public class PositiveOrNot_2 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        if(a<0) System.out.println("The Number You Input is Negative :");
    
        else System.out.println("The Number You Input is Positive :");
    }
    
}
