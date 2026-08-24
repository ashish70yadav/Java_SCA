package Revision;

public class UseEMP {
    public static void main(String[] args) {
        EMP e = new EMP("Ashish", 22);
        EMP f = new EMP("Ravi", 25);
        EMP g = new EMP("Pawan", 26);
        e.show();
        f.show();
        g.show();
        e.showNextId();
        {
            EMP x = new EMP("Vikram", 20 );
            EMP y = new EMP("Anand", 18);
            y.show();
            x.showNextId();
            // to Call Garbage Collector.
            x=y=null;
            System.gc();
            System.runFinalization();
        }
        e.showNextId();
    }

}
