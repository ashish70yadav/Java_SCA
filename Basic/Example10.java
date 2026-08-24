/*  WAP to Ccalculate Hypotenuse using Pythagoras theorem . user Will paas  base and perpendicular 
 through Command line Argument and Assume that they are of type int .  */

package Basic;

public class Example10 {
    public static void main(String[] args) {
        int base, perpendicular;
        base = Integer.parseInt(args[0]);
        perpendicular = Integer.parseInt(args[1]);
        double Hypotenuse;
        Hypotenuse = Math.sqrt(Math.pow(base, 2)+ Math.pow(perpendicular, 2));
        System.out.println("Hypotenouse = "+ Hypotenuse);
    }
}
