import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car C1 = new Car();

        System.out.println("Enter Plate number Of the Car : ");
        String platNumber = sc.nextLine();
        System.out.println("Enter Chasis Number Of the Car : ");
        String chasisNumber = sc.nextLine();
        System.out.println("Enter Color Of the Car : ");
        String color = sc.nextLine();
        System.out.println("Enter Model Of the Car : ");
        int model = sc.nextInt();
        System.out.println("Enter Engine Capacity Of the Car : ");
        int engineCapacity = sc.nextInt();
        
        
        C1.setDetails(model, platNumber, chasisNumber, engineCapacity, color);
        System.out.println("Car details are here ");
        C1.displatDetails();
    }
}

class Car {
    int model;
    String plateNumber;
    String chasisNumber;
    int engineCapacity;
    String Color;

    public void setDetails(int a , String b , String  c , int d , String e){
        model = a;
        plateNumber = b;
        chasisNumber = c;
        engineCapacity = d;
        Color = e;

    }

    public void displatDetails(){
        System.out.println("Details of the car ");
        System.out.println("Model : " + model + " ,NumberPlate : " + plateNumber + " ,ChasisNumber : "+ chasisNumber + " , Engine Capacity : " + engineCapacity + ", Color : " + Color  );
    }

}
