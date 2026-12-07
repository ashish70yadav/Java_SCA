package Collections.Maps.SMS;

import java.util.*;

public class StudentService {
    private List<Student> stList;
    private Map<Integer,Student> stMap;

    public StudentService(){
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
    public void viewAllStudents(){
        if(stMap.isEmpty()){
            System.out.println("Record Not Found! ");
            return;
        }
        for(Student s : stList){
            System.out.println(s);
        }
    }
    public void searchStudentById(int roll){
        Student s = stMap.get(roll);
        if(s==null){
            System.out.println("Roll no Not Found!");
            return ;
        }
        System.out.println(s);
    }
    public void enrollStudentInCourse(int roll, String course){
        Student s = stMap.get(roll);
        if(s==null){
            System.out.println("Roll no Not Found!");
            return ;
        }
        if(s.enrollCourses(course)){
            System.out.println("Student "+roll+" successfully enrolled in course "+course);
        } else {
            System.out.println("Student "+roll+" already enrolled in course "+course);
        }
    }
    public void dropCourse(int roll, String course){
        Student s = stMap.get(roll);
        if(s==null){
            System.out.println("Roll no Not Found!");
            return ;
        }
        if(s.removeCourses(course)){
            System.out.println("Course "+course+" successfully removed from "+roll);
        } else {
            System.out.println("Student "+roll+" not enrolled in course "+course);
        }
    }
    public void getCourses(int roll){
        Student s = stMap.get(roll);
        if(s==null){
            System.out.println("Roll no Not Found!");
            return ;
        }
        Set<String> courseNames = s.getCourseNames();
        if (courseNames.isEmpty()){
            System.out.println("Student "+roll+" not enrolled in any courses yet! ");
        }else {
            System.out.println(courseNames);
        }
    }
}
