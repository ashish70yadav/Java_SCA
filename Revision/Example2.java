package Revision;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row , col ;
        System.out.println("Enter the Row and Column Size ");
        row = sc.nextInt();
        col = sc.nextInt();
        System.out.println("Enter Values ");
        int [] [] arr = new int[row][col];

        for(int i = 0 ; i < row ; i++ ){
            for (int j = 0; j < col; j++) {
                arr [i] [j] = sc.nextInt();
            }
        }

        int[]sum = new int [row];
        System.out.println("Your Inputs ");
        for(int i = 0; i < row; i++){
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i] [j]+" ");
                sum [i] += arr[i][j];
            }
            System.out.println();
        }
        for (int i = 0; i < row; i++) {
            System.out.println("Sum of row "+i+" is "+sum[i]);
        }
    }
}
