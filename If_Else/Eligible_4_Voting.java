// WAP to accept age of the user from Command line args and check whether the user is 
// eligible for voting or Not. If the age given is negative then your code should
// dispay the message Invalid Age! .

package If_Else;

public class Eligible_4_Voting {
    public static void main(String[] args) {
        int a = Integer.parseInt(args [0]);
        if (a>=18) System.out.println("Eligible for voting ");
        else if (a<0) System.out.println("Invalid Age!");
        else System.out.println("Not Eligible for Voting .");
    }
}
