package Loops;

import java.util.Scanner;

public class Initilation_type_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer number : ");
        int n = sc.nextInt();
        System.out.println("Previous Number is ");
        for( ; n>=1;n--){
            System.out.print(n+" ");
        }
    }
}