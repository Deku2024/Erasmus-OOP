public class Time {
    private int hours;
    private int minutes;

    public Time(int hours, int minutes){
        if(hours > 23){
            this.hours = 23;
        }
        if(hours < 0){
            this.hours = 0;
        }
        else{
            this.hours = hours;
        }

        if(minutes > 59){
            this.minutes = 59;
        }

        if(minutes < 0){
            this.minutes = 0;
        }

        else{
            this.minutes = minutes;
        }

    }

    public int getHour(){
        int out = this.hours;
        return out;
    }

    public int getMinute(){
        int out = this.minutes;
        return out;
    }

    public void addTimes(Time otherTime){
        this.minutes += otherTime.getMinute();
        if(this.minutes > 59){
            this.minutes -= 59;
            this.hours += 1;
        } 

        this.hours += otherTime.getHour();
        if(this.hours > 23){
            this.hours -= 23;
        } 
    }
}
