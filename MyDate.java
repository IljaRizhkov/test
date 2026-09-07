import java.util.Scanner;

//class
public class MyDate {
    private int day, month, year;

//constructor
    public MyDate(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public boolean setDay(int day){
        if (validDay(day, this.month, this.year)){
            this.day=day;
            return true;
        }
        return false;
    }
    public boolean setMonth(int month){
        if(validDay(this.day,month, this.year)){
            this.month=month;
            return true;
        }
        return false;
    }
    public boolean setYear(int year){
        if(validDay(this.day,this.month, year)){
            this.year=year;
            return true;
        }
        return false;
    }

    public int getDay(){
        return day;
    }
    public int getMonth(){
        return month;
    }
    public int getYear(){
        return year;
    }

    public boolean validDay(int day, int month, int year){

        if (year < 0) {
            return false;
        }
        if (month < 1 || month > 12) {
            return false;
        }
        if (day < 1){
            return false;
        }
        if (month == 2){
            if ((year % 400 ==0) || (year % 4 ==0 && year % 100 != 0)){
                return day <=29;
            } else {
                return day <= 28;
            }
        }
        if (month == 4 || month == 6 || month ==9 || month == 11){
            return day <= 30;
        }

        return day <= 31;
    }


    //finalizer object is destroyed by the Garbage Collector
    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }

    public static void main(String[] args){
        try{
            int day = 12, month = 4, year = 2026;
            MyDate date = new MyDate(day, month, year);
            Scanner myObj = new Scanner (System.in);

            System.out.println("Date: ");
            System.out.println(date.getDay() + "/" + date.getMonth() + "/" + date.getYear());

            System.out.println("Enter a year: ");
            int newyear = myObj.nextInt();
            if(!date.setYear(newyear)){
                System.out.println("The year is not valid! Will be used previous year.");
            }

            System.out.println("Enter a month:");
            int newmonth = myObj.nextInt();
            if(!date.setMonth(newmonth)){
                System.out.println("The month is not valid! Will be used previous month.");
            }

            System.out.println("Enter a day: ");
            int newday = myObj.nextInt();
            if(!date.setDay(newday)){
                System.out.println("The day is not valid! Will be used previous day.");
            }

            System.out.println("New date: " + date.getDay() + "/" + date.getMonth() + "/" + date.getYear());

        }
        catch(Exception e){
            System.out.println("INVALID INPUT!");
        }
    }   
}

