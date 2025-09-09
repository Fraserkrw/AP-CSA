public class Date {
    
    public static void main(String[] args) {
        String americanDate, europeanDate;
        String dayOfTheWeek = "Tuesday";
        int day = 9;
        String month = "September";
        int year = 2026;
        americanDate = "American format: " + dayOfTheWeek + ", " + month + " " + day + ", " + year;
        europeanDate = "European format: " + dayOfTheWeek + " " + day + " " + month + " " + year;
        
        System.out.println(americanDate);
        System.out.println(europeanDate);
    }
}