class Person {
    String name;
    int age;
    
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    double salary;
    
    Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }
    
    void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Lương: " + salary);
    }
}

public class Bai2_Employee {
    public static void main(String[] args) {
        Employee emp = new Employee("Trần Thị B", 25, 15000000);
        emp.displayInfo();
    }
}
