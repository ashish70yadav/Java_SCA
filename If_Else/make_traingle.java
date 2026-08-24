// WAP to accept 3 int from Command line args and check whether they make up a 
// valid traingle or Not .

package If_Else;

public class make_traingle {
    public static void main(String[] args) {
        int a = Integer.parseInt(args [0]);
        int b = Integer.parseInt(args [1]);
        int c = Integer.parseInt(args [2]);
        if (a+b>c && a+c>b && b+c>a) System.out.println("The sides you inputed is a valid traingle");
        else System.out.println("The sides you inputed is Invalid Tranigle! ");
    }

}