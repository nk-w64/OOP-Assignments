package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> v = new ArrayList<>();

    public void addPoint(Point p) {
        v.add(p);
    }

    public double calculatePerimeter() {
        if (v.size() < 3) return 0;
        double perimeter = 0;
        for (int i = 0; i < v.size(); i++) {
            perimeter += v.get(i).distance(v.get((i + 1) % v.size()));
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (v.size() < 3) return 0;
        return calculatePerimeter() / v.size();
    }

    public double getLongestSide() {
        if (v.size() < 3) return 0;
        double longestSide = 0;
        for (int i = 0; i < v.size(); i++) {
            double sideLen = v.get(i).distance(v.get((i + 1) % v.size()));
            longestSide = Math.max(longestSide, sideLen);
        }
        return longestSide;
    }
}
