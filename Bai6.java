class Employee {
    double getSalary() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary;
    
    FullTimeEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
    
    @Override
    double getSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;
    
    PartTimeEmployee(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    double getSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class Bai6_Employee {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];
        employees[0] = new FullTimeEmployee(20000000);
        employees[1] = new PartTimeEmployee(50000, 160);
        employees[2] = new FullTimeEmployee(15000000);
        
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Lương nhân viên " + (i + 1) + ": " + employees[i].getSalary());
        }
    }
}
