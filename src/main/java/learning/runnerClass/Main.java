package learning.runnerClass;

import learning.modelClass.Student;
import learning.serviceClass.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //this is to define data
        Student student = new Student(1,"deepesh","ktm","1234");
        Student student2 = new Student();

        //we  need to make an instance of Scanner for console input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name");
//        String name = sc.nextLine();
        student2.setName(sc.nextLine());

        //this is to use the service to print that data
        StudentService service  = new StudentService();
        service.displayDetails(student);
        System.out.println("Console student");
        service.displayDetails(student2);
    }
}
