abstract class Employee {
    String id;
    String name;
    
    Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public abstract double calculateSalary();
}

class OfficeEmployee extends Employee {
    double fixedSalary;
    
    OfficeEmployee(String id, String name, double fixedSalary) {
        super(id, name);
        this.fixedSalary = fixedSalary;
    }
    
    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}

class SalesEmployee extends Employee {
    double baseSalary;
    double commission;
    
    SalesEmployee(String id, String name, double baseSalary, double commission) {
        super(id, name);
        this.baseSalary = baseSalary;
        this.commission = commission;
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + commission;
    }
}

public class Bai10_AbstractEmployee {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];
        employees[0] = new OfficeEmployee("NV001", "Nguyễn Văn A", 15000000);
        employees[1] = new SalesEmployee("NV002", "Trần Thị B", 10000000, 5000000);
        employees[2] = new OfficeEmployee("NV003", "Lê Văn C", 12000000);
        
        double totalSalary = 0;
        
        for (int i = 0; i < employees.length; i++) {
            double salary = employees[i].calculateSalary();
            System.out.println("Lương " + employees[i].name + ": " + salary);
            totalSalary += salary;
        }
        
        System.out.println("\nTổng lương công ty: " + totalSalary);
    }
}
