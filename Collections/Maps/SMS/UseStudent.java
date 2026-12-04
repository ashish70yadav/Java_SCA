package Collections.Maps.SMS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UseStudent {
    private List<Student> stList;   
    private Map<Integer,Student> stMap;
    
    public UseStudent(){
        stList = new ArrayList<>();
        stMap = new HashMap<>(); 
    } 

    public void addStudent(int roll, String name){
        if (stMap.containsKey(roll)) {
            System.out.println("Roll no "+roll+" Already Present.");
            return ;
        }
        Student s = new Student(roll, name);
        stMap.put(roll, s);
        stList.add(s);
        System.out.println("Student with roll "+roll+" is Added Successfully.");
    }

    public void removeStudent(int roll){
        Student s = stMap.get(roll);
        if(s==null){
            System.out.println("Roll no Not Found!");
            return ;
        }
        stMap.remove(roll);
        stList.remove(s);
        System.out.println("Student Remove Successfully.");
    }
}
