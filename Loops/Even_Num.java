// Even Number 1 to 20 

package Loops;

public class Even_Num {
    public static void main(String[] args) {
        int i;
        // for(i = 1; i<=20;i++){
        // if (i%2==0) {
        // System.out.print(i+" ");
        // }
        
        // -------> OR <-------

        for (i = 2; i <= 20; i += 2)
            System.out.print(i + " ");

    }
}
