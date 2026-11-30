import java.lang.Math;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        int out = this.x;
        return out;
    }

    public int getY(){
        int out = this.y;
        return out;
    }

    public double distance(Point otherPoint){
        int x = Math.abs(this.getX() - otherPoint.getX());
        int y = Math.abs(this.getY() - otherPoint.getY());

        double distance = Math.sqrt(x*x + y*y);
        return distance;
    }
}
