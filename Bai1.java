class Person {
    String name;
    int age;
    
    void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
    }
}

class Student extends Person {
    String studentId;
    
    @Override
    void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Mã sinh viên: " + studentId);
    }
}

public class Bai1_Person {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Nguyễn Văn A";
        student.age = 20;
        student.studentId = "SV001";
        
        student.displayInfo();
    }
}
