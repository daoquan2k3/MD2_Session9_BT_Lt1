package ss9;

import java.util.Scanner;

public class ss9_lt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle r = new Rectangle();
        System.out.println("Nhập chiều rộng: ");
        r.width = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập chiều cao: ");
        r.height = Double.parseDouble(sc.nextLine());
        r.printInfo();
    }
    public static class Rectangle {
        private double width;
        private double height;
        public Rectangle() {}
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        public double getWidth() {return width;}
        public void setWidth(double width) {this.width = width;}
        public double getHeight() {return height;}
        public void setHeight(double height) {this.height = height;}

        public double getArea() {return width * height;}
        public double getPerimeter() {return (width + height)*2;}


        public void printInfo(){
            System.out.println("Diện tích hcn là: " + getArea());
            System.out.println("Chu vi hcn là: " + getPerimeter());
        }
    }
}
