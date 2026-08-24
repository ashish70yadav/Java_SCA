// WAP to accept 3 int from the user (Command line args) and find out the greatest number amongst them. 
// Do not any Logical operator. Assume that all 3 number will be Unique .

package If_Else;

public class GreatestNum {
    public static void main(String[] args) {
        int a, b, c;
        a = Integer.parseInt(args[0]);
        b = Integer.parseInt(args[1]);
        c = Integer.parseInt(args[2]);
        if (a > b) {
            if (a > c)
                System.out.println(a + " is Greatest ");
            else
                System.out.println(c + " is Greatest ");
        } else {
            if (b > c)
                System.out.println(b + " is greatest");
            else
                System.out.println(c + " is Greastest ");
        }
    }
}