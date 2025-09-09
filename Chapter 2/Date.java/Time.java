public class Time {
    public static void main(String[] args) {
        double hour = 12.75; //Assuming it is approximately 12:45pm when starting
        double minute = hour * 60;
        double second, secondsRemaining;
        double startTime;
        
        second = startTime = hour * 60 * 60;
        System.out.println("Seconds since midnight: " + second + "s");
        secondsRemaining = (24*60*60) - second;
        System.out.println("Seconds remaining in the day: " + secondsRemaining + "s");
        System.out.println("Percentage of day that has passed: " + (second/(24*60*60))*100 + "%");
        
       hour = 13.0; //Assuming it is approximately 1pm when I am finished
       minute = hour * 60;
       second = hour * 60 * 60;
       
       System.out.println("Seconds since starting project: " + (second - startTime) + "s");
        
    }
}