package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point dest) {
        return Math.sqrt((x - dest.x) * (x - dest.x) + (y - dest.y) * (y - dest.y));
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
