package Company;

public class Emp {
    private int age;
    private String name;
    private  int id;
    private static int nextId = 1;
    public  Emp (String str , int a){
        name = str ;
        age = a;
        id = nextId++;
    } 
    public void Show (){
        System.out.println("Id = "+id+", name = "+name+", age = "+ age);
    }
    public void ShowNextId(){
        System.out.println("Id of the next Emp will be "+nextId);
    }
}
