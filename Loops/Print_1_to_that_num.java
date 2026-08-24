// WAP to accept an int from the user & calculate and Print the Sum of all the Number from 1 to that Number .

package Loops;

import java.util.Scanner;

public class Print_1_to_that_num {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the Number : ");

        int n = sc.nextInt();
        int sum = 0;
        for(int i =1 ; i<=n ; i++){
            System.out.print(i+ "  ");
            sum+=i;
        }
        System.out.println();
        System.out.println("Sum = "+ sum);


        // -----> OR Previous <-----


        // int n ,sum; 
        // n = sc.nextInt();
        // for(sum =0;n>0;n--){
        //     System.out.print(n+"  ");
        //     sum+=n;
        // }
        // System.out.println();
        // System.out.println("Sum = "+sum);

    }
}