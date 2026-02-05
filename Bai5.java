class Vehicle {
    String brand;
    
    void start() {
        System.out.println("Xe đang khởi động...");
    }
}

class Car extends Vehicle {
    int seatCount;
}

class ElectricCar extends Car {
    double batteryCapacity;
}

public class Bai5_Vehicle {
    public static void main(String[] args) {
        ElectricCar eCar = new ElectricCar();
        eCar.brand = "Tesla";
        eCar.seatCount = 5;
        eCar.batteryCapacity = 75.0;
        
        System.out.println("Hãng xe: " + eCar.brand);
        System.out.println("Số chỗ ngồi: " + eCar.seatCount);
        System.out.println("Dung lượng pin: " + eCar.batteryCapacity + " kWh");
        eCar.start();
    }
}
