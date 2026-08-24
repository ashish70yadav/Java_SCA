//  Addition of 2 Number from Accepting them from user

package Basic;

import java.util.Scanner;

public class sum_of_two_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int a,b;
        System.out.println("Enter the First Number ");
        a =sc.nextInt();
        System.out.println("Enter the Second Number");
        b =sc.nextInt();
        System.out.println("The Number is "+a+" , "+b );
        System.out.println("Sum is = "+(a+b));
    }
}
