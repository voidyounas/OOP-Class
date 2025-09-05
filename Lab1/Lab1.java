public class Lab1 {
    public static void main(String[] args) {

        CourseResult C1 = new CourseResult();
        CourseResult C2 = new CourseResult();

        C1.studentname = "Rehman";
        C1.coursename = "OOP";
        C1.grade = "A";

        C2.studentname = "Hisham";
        C2.coursename = "PF";
        C2.grade = "A";

        C1.display();
        C2.display();

    }
    
}//end of Lab1 Class 

class CourseResult{

    String studentname;
    String coursename;
    String grade;

    public void display(){
        System.out.println("Student Name is : " + studentname + " Course is : " + coursename + "Grade is : " + grade);
    }

}//end of CourseResult class 
