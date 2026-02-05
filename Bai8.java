class Person {
    String name;
    
    Person(String name) {
        this.name = name;
    }
    
    public void introduce() {
        System.out.println("Xin chào, tôi tên là " + name);
    }
}

class Teacher extends Person {
    String subject;
    
    Teacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }
    
    @Override
    public void introduce() {
        super.introduce();
        System.out.println("Tôi dạy môn " + subject);
    }
}

public class Bai8_Teacher {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Nguyễn Văn C", "Lập trình Java");
        teacher.introduce();
    }
}
