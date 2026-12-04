package Collections.Maps;

import java.util.Map;
import java.util.TreeMap;

class Student{
    private int roll;
    private String name;
    private double per;

    public Student(int roll, String name, double per) {
        this.roll = roll;
        this.name = name;
        this.per = per;
    }

    public int getRoll() {
        return roll;
    }

    @Override
    public String toString() {
        return "Student:roll=" + roll + ", name=" + name + ", per=" + per ;
    }

    
}
public class Example6 {
    static void main(String[] args) {
        Map<Integer,Student> students = new TreeMap<>();
        Student s1 = new Student(45, "Ashish", 78.96);
        Student s2 = new Student(36, "Mahesh", 90.96);
        Student s3 = new Student(39, "Ramesh", 88.06);
        Student s4 = new Student(4, "Vikram", 77.63);

        students.put(s1.getRoll(), s1);
        students.put(s2.getRoll(), s2);
        students.put(s3.getRoll(), s3);
        students.put(s4.getRoll(), s4);

        for(Map.Entry<Integer,Student> entry:students.entrySet()){
            System.out.println("Roll: "+entry.getKey()+" \tStudent: "+entry.getValue());
        }

    }
}
