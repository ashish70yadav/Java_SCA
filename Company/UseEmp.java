package Company;

public class UseEmp {
    public static void main(String[] args) {
        Emp e = new Emp("Ashish",21);
        Emp f = new Emp("Vikram", 20);
        Emp g = new Emp("Pawan", 25);
        e.Show();
        f.Show();
        g.Show();
        e.ShowNextId();
        f.ShowNextId();
        g.ShowNextId();
        
    }
    
}
