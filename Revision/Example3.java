package Revision;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int row, col;
        System.out.println("Enter Row and Column Size ");
        row = sc.nextInt();
        col = sc.nextInt();
        System.out.println("Enter Values ");
        int arr [][] =new int [row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();            }
        }


    }
}
