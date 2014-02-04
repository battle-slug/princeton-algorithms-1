package com.demshin.algorithms1;
/*************************************************************************
 * Name:
 * Email:
 *
 * Compilation:  javac Point.java
 * Execution:
 * Dependencies: StdDraw.java
 *
 * Description: An immutable data type for points in the plane.
 *
 *************************************************************************/

import java.util.Comparator;

public class Point implements Comparable<Point> {

    
    public final Comparator<Point> SLOPE_ORDER = new BySlope();       // YOUR DEFINITION HERE
    private final int x;                              // x coordinate
    private final int y;                              // y coordinate

    // compare points by slope
    
   
    

    // create the point (x, y)
    public Point(int x, int y) {
        /* DO NOT MODIFY */
        this.x = x;
        this.y = y;
    }
    
    private class BySlope implements Comparator<Point> 
    {
        public int compare(Point p1, Point p2) {
            //Point p = new Point(x, y);
            double slope2 = slopeTo(p2);
            double slope1 = slopeTo(p1);
            
            if (slope1 < slope2) return -1;
            else if (slope1 > slope2) return +1;
            else return 0;
        }
        
    }

    // plot this point to standard drawing
    public void draw() {
        /* DO NOT MODIFY */
        StdDraw.point(x, y);
    }

    // draw line between this point and that point to standard drawing
    public void drawTo(Point that) {
        /* DO NOT MODIFY */
        StdDraw.line(this.x, this.y, that.x, that.y);
    }

    // slope between this point and that point
    
    public double slopeTo(Point that) {
        double slope = 0;
        if (compareTo(that) == 0) {
            return Double.NEGATIVE_INFINITY;
        }
        if (this.x-that.x != 0 && this.y - that.y != 0) {
            slope = ((double) this.y - (double) that.y) / (this.x-that.x); 
            }
        else if (this.x-that.x != 0 && this.y - that.y == 0) slope = +0.0;
        else if (this.x-that.x == 0 && this.y - that.y != 0) {
            slope = Double.POSITIVE_INFINITY;
        }
        return slope;
        /* YOUR CODE HERE */
    }
    // is this point lexicographically smaller than that one?
    // comparing y-coordinates and breaking ties by x-coordinates
    public int compareTo(Point that) {
        /* YOUR CODE HERE */
        if (this.y < that.y) return -1;
        if (this.y > that.y) return +1;
        if (this.x < that.x) return -1;
        if (this.x > that.x) return +1;
        return 0;
    }

    // return string representation of this point
    public String toString() {
        /* DO NOT MODIFY */
        return "(" + x + ", " + y + ")";
    }

    // unit test
    public static void main(String[] args) {
        /* YOUR CODE HERE */
    }
}