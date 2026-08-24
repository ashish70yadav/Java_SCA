// WAP to Accept Two Int From Command Line Argument and Find Out the greater Number
//  Amongst Them. Consider Equality of Number also .

package If_Else;

public class CheckGreatestNum {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        if(a<b) System.out.println(b+ " is Greater Number :");
        else if (a>b) System.out.println(a+ " is Greater Number ");
        else System.out.println("Both are Equal Number");
    }
}
