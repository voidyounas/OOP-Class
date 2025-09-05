public class DateDemo {
    public static void main(String[] args) {

        Date date1 , date2;

        date1 = new Date();
        date2 = new Date();

        date1.day = 7;
        date1.month = "January";
        date1.year = 2004;

        date2.day = 4;
        date2.month = "March";
        date2.year = 2009;

        System.out.println("Date 1");
        date1.displayDate();

        System.out.println("Date 2");
        date2.displayDate();

    }
}

class Date {

    String month;
    int day;
    int year;

    public void displayDate(){
        System.out.println(month +" " + day + " " + year);
    }
}//end of Date 
