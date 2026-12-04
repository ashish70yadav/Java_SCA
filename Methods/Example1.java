package Methods;

public class Example1 {
    public static void greeting() {
        System.out.println("Good Morning: ");
    }

    public static void pgreeting(String name) {
        System.out.println("Good Morning " + name);
    }

    public static void main(String[] args) {
        greeting();
        greeting();
        greeting();
        pgreeting("Ashish");
        pgreeting("Pawan");
        pgreeting("Rohit");
        pgreeting("Amit");


    }

}
