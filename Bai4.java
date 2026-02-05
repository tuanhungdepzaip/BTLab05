class Shape {
    double getArea() {
        return 0;
    }
}

class Rectangle extends Shape {
    double width;
    double height;
    
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    double getArea() {
        return width * height;
    }
}

public class Bai4_Shape {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5, 10);
        System.out.println("Diện tích hình chữ nhật: " + rect.getArea());
    }
}
