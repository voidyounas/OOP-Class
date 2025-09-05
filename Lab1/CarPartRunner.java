import java.util.Scanner;

class CarPart{

    String modelNumber;
    String partNumber;
    String Cost;

    public void setParameter(String x , String y , String z){
        modelNumber = x;
        partNumber = y;
        Cost = z;
    }

    public void display(){
        System.out.println("Model Nmber : "+ modelNumber + " Part Number : " + partNumber + " Cost : " + Cost );
    }

}

public class CarPartRunner {
    public static void main(String[] args) {

        CarPart car1 = new CarPart();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Model Number :  ");
        String x = sc.nextLine();
        System.out.print("Enter Part Number :  ");
        String y = sc.nextLine();
        System.out.print("Enter cost :  ");
        String z = sc.nextLine();

        car1.setParameter(x, y, z);
        car1.display();
    }
    
}
