// WAP to accept a character from command line args and check whether it is a vowel or Not . 
// Assume that the user will input Capital Leter Only .


package If_Else;

public class vowelOrNot {
    public static void main(String[] args) {
        String str = args[0];
        char ch = str.charAt(0);
        if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
            System.out.println("The Char You Inputed is Vowel ");
        }
        else System.out.println("The Char You Inputed is Not Vowel ");
    }
}
