package Loops;

import java.util.Scanner;

public class Infinit_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer number : ");
        int n = sc.nextInt();
        for (; ; ) {
            System.out.print(n + " ");
            n--;
        }
    }
}
