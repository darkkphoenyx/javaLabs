package learning.serviceClass;

import learning.modelClass.Student;

public class StudentService {
   public void displayDetails(Student student){
        System.out.println("id: "+student.getId());
        System.out.println("name: "+student.getName());
        System.out.println("address: "+ student.getAddress());
        System.out.println("phone number: "+student.getPhoneNumber());
    }
}
