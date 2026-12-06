package Collections.Maps;

import java.util.Map;
import java.util.TreeMap;

class Student{
    private int roll;
    private String name;
    private double per;

    public Student(int roll, double per, String name) {
        this.roll = roll;
        this.per = per;
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    @Override
    public String toString() {
        return "Student:roll= " + roll + ", name='" + name  +", per=" + per ;
    }
}
public class Example6 {
    static void main(String[] args) {
        Map<Integer,Student> students = new TreeMap<>();
        Student s1 = new Student(10,86.7,"Ashish");
        Student s2 = new Student(5,56.7,"Mahesh");
        Student s3 = new Student(15,96.7,"Raju");
        Student s4 = new Student(3,87.6,"Vikram");
        students.put(s1.getRoll(), s1);
        students.put(s2.getRoll(), s2);
        students.put(s3.getRoll(), s3);
        students.put(s4.getRoll(), s4);

        for(Map.Entry<Integer,Student> entry: students.entrySet()){
            System.out.println("Rpll: "+ entry.getKey()+" Student: "+entry.getValue());
        }
    }
}
