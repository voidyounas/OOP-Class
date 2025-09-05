import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        Time T1 = new Time();

        System.out.print("Enter seconds : ");
        int seconds = sc.nextInt();
        System.out.print("Enter minutes : ");
        int minutes = sc.nextInt();
        System.out.print("Enter hours : ");
        int hours = sc.nextInt();

        T1.getTime(seconds, minutes, hours);
        T1.displayTime();
    }
}

class Time {

    int seconds;
    int minutes;
    int hours;

    public void getTime(int x , int y , int z){
        seconds = x;
        minutes = y;
        hours = z;
    }

    public void displayTime(){
        System.out.println("The time is : " + hours + " hours , " + minutes + " minutes and " + seconds + " seconds");
    }

}
