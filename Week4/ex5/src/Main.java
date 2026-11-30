public class Main {
    public static void main(String[] args){
        Time time1 = new Time(5,20);
        Time time2 = new Time(20,50);

        System.out.println("Time1 = " + time1.getHour() + ":" + time1.getMinute());
        System.out.println("Time2 = " + time2.getHour() + ":" + time2.getMinute());

        System.out.println("We add the two times");
        time1.addTimes(time2);
        System.out.println("Time1 = " + time1.getHour() + ":" + time1.getMinute());
    }
}
