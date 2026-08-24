//WAP to Accept an Int from Command line args and check Whether it is a multiple of 2 only
// or a multiple of 3 only or a multiple of both 2 & 3 or Neither a Multiple of 2 Nor 3

package If_Else;
public class MultipleOf_2_and_3 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args [0]);
        if(a%2==0 && a%3==0)System.out.println(a+ "  is multiple of 2 & 3 both ");
        else if(a%3==0) System.out.println(a+ "  is multiple of 3 only ");
        else if(a%2==0) System.out.println(a+ "  is multiple of 2 only ");  
        else System.out.println(a+ " is Neither a Multiple of 2 Nor 3");      
    }
}

