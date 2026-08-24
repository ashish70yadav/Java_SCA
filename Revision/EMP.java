// WAP to Create a class EMP Having the following member.
// (i) Age - It should be an int for storing age of the EMP .
// (ii) Name - It should be string for storing name of the EMP .
// (iii) ID - It should be an int for storing ID of the EMP .
//--> Provide following method also in your class.. 
//(i) A Parameterize Constructor to accept age & name and initialize the object.
//(ii) A Method show to display ID, Name , age of EMP.
//(iii) A method called show next ID for displaying ID of the next EMP.
//--> Some Important point ...
//(i) It should be autometically allocated by the class.
//(ii) ID should be Unique.
//(iii) ID should be Continuous

package Revision;

public class EMP {
private int age;
        private String name;
        private int Id;
        private static int nextID =1;
        public EMP (String str, int a){
            name = str;
            age = a;
            Id = nextID++;
        }
        public void show(){
            System.out.println("Id = "+Id+" Name = "+name+"Age = "+age);
        }
        public void showNextId(){
            System.out.println("Id of the Next EMP will be "+nextID);
        }
        protected void finalize(){
            --nextID;
        }
}
