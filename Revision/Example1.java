package Revision;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        System.out.println("Enter Row & Column Size");
        row = sc.nextInt();
        col = sc.nextInt();
        int[][] arr = new int[row][col];
        System.out.println("Enter Values : ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        System.out.println("Your Input is ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j] + " ");
                sum += arr[i][j];
            }
            System.out.println();
        }
        System.out.println("Sum is " + sum);
        System.out.println("Avg is " + (float) sum / (row + col));
    }
}
