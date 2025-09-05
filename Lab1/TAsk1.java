

public class TAsk1 {
    public static void main(String[] args) {

        Student S1 = new Student();
        Student S2 = new Student();

        S1.Name = "Rehman";
        S1.registrationNumber = "Sp25-BCS-070";
        S1.semester = "2nd";
        S1.section = "B";

        S2.Name = "Younas";
        S2.registrationNumber = "SP25-BCS-090";
        S2.semester = "2nd";
        S2.section = "B";

        System.out.println("Student 1  Details");
        S1.displayDetails();

        System.out.println("Student 2 Details ");
        S2.displayDetails();


    }
}

class Student{

    String Name;
    String registrationNumber;
    String semester;
    String section;


    public void displayDetails(){
        System.out.println("Name : " + Name + " , Registration Number : " + registrationNumber + " , Semester : " + semester + " , Section : " + section);
    }
}
