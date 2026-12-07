package Collections.Maps.SMS;


import java.util.Scanner;

public class UseStudent {
    static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        StudentService serv = new StudentService();
        int choice;
        int roll;
        String name;
        String course;
        do {
            System.out.println("Select an option");
            System.out.println("1.Add Student");
            System.out.println("2.Remove Student");
            System.out.println("3.View All Student");
            System.out.println("4.Search Student");
            System.out.println("5.Enroll Course");
            System.out.println("6.Drop Course");
            System.out.println("7.View Student Courses");
            System.out.println("8.Exit");
            System.out.println("Enter Choice");
            choice = kb.nextInt();
            switch (choice){
                case  1->{
                    System.out.println("Enter Roll");
                    roll = kb.nextInt();
                    System.out.println("Enter Name");
                    kb.nextLine();
                    name = kb.nextLine();
                    serv.addStudent(roll,name);
                }
                case 2->{
                    System.out.println("Enter roll to be remove");
                    roll = kb.nextInt();
                    serv.removeStudent(roll);
                }
                case 3->{
                    serv.viewAllStudents();
                }
                case 4->{
                    System.out.println("Enter roll to be searched");
                    roll = kb.nextInt();
                    serv.searchStudentById(roll);
                }
                case 5->{
                    System.out.println("Enter roll");
                    roll = kb.nextInt();
                    System.out.println("Enter course");
                    kb.nextLine();
                    course = kb.nextLine();
                    serv.enrollStudentInCourse(roll,course);
                }
                case 6->{
                    roll = kb.nextInt();
                    System.out.println("Enter course");
                    kb.nextLine();
                    course = kb.nextLine();
                    serv.dropCourse(roll,course);
                }
                case 7->{
                    System.out.println("Enter roll for displaying Courses");
                    roll = kb.nextInt();
                    serv.getCourses(roll);
                }
                case 8->{
                    System.out.println("Thank You!");
                }
                default -> {
                    System.out.println("Wrong Choice! Tyr Again");
                }
            }
        }while (choice !=8);
    }
}
