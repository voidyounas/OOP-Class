import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle R1 = new Rectangle();

        System.out.println("Enter the length of  the Rectangle : ");
        double length = sc.nextDouble();

        System.out.println("Enter the width of the Rectangle : ");
        double width = sc.nextDouble();

        R1.setDetails(length, width);

        System.out.println("Area");
        R1.calculateArea();

        System.out.println("Perimeter");
        R1.calculatePerimeters();
    }
}

class Rectangle{
    double length;
    double width;

    public void setDetails(double a , double b){
        length = a;
        width = b;
    }

    public void calculateArea(){
        double area = length * width ;
        System.out.println("Area of Rectangle is :  " + area);
    }

    public void calculatePerimeters(){
        double Perimeter = 2 * (length + width);
        System.out.println("Perimeter of Rectangle is : "+ Perimeter );
    }
}
