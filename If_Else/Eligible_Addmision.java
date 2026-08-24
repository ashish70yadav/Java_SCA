// Addmission to a professional Course is given According to the following Criteria :
// --> marks in phy >= 50 AND marks in chem >= 55 AND marks in math >= 60 AND. AND 
// Total in all 3 sub>=220 OR total in maths + phy>=130.

// WAP to accept marks in P,C,M from the user (command line args) check whether 
// the user is eligible for addimiddion or Not. Do not use any logical Operator.

package If_Else;

public class Eligible_Addmision {
    public static void main(String[] args) {
            int phy, maths, chem ;
            phy = Integer.parseInt(args [0]);
            maths = Integer.parseInt(args[1]);
            chem = Integer.parseInt(args [2]);
            if (phy >= 50 && maths >=60 && chem >=55){
                if(phy+maths+chem>=220 || maths+phy>=130){
                    System.out.println("Eligible for Addimission"); 
                }
                else System.out.println("Not Eligible for Addimission");
            }
            else System.out.println("Not Eligible for Addimission");
    }
}
