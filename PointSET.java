package com.demshin.algorithms1;

public class PointSET {
   private SET<Point2D> BST;
   
   public PointSET() {
       BST = new SET<Point2D>(); // construct an empty set of points
   }
   public boolean isEmpty() {
       return BST.isEmpty(); 
   }                        // is the set empty?
   public int size() {
   return BST.size(); 
   }// number of points in the set
   
   public void insert(Point2D p) {
       if (p == null) throw new NullPointerException();
       BST.add(p);
   }                  // add the point p to the set (if it is not already in the set)
   public boolean contains(Point2D p) {
       return BST.contains(p);
   }             // does the set contain the point p?
   public void draw() {
       if (BST.isEmpty()) throw new NullPointerException();
       StdDraw.show(0);
       for (Point2D p : BST) {
           StdDraw.point(p.x(), p.y());
       }
       StdDraw.show(0);
   }                             // draw all of the points to standard draw
   public Iterable<Point2D> range(RectHV rect) {
       if (BST.isEmpty()) throw new NullPointerException();
       if (rect == null) throw new NullPointerException();
       Stack<Point2D> stack = new Stack<Point2D>();
       Point2D pMin = new Point2D(rect.xmin(), rect.ymin());
       Point2D pMax = new Point2D(rect.xmax(), rect.ymax());
       for (Point2D p : BST) {
       if (p.x() >= pMin.x() && p.y() >= pMin.y() && p.x() <= pMax.x() && p.y() <= pMax.y()) {
           stack.push(p);
       }
           
       }
       return stack;
   }    // all points in the set that are inside the rectangle
   public Point2D nearest(Point2D p) {
       if (p == null) throw new NullPointerException();
       if (BST.isEmpty()) return null;
       Point2D that = BST.min();
       double distance = p.distanceSquaredTo(that);
       for (Point2D pp : BST) {
           if (p.distanceSquaredTo(pp) < distance) {
               distance = p.distanceSquaredTo(pp);
               that = pp;
           }
       }
       return that;
   }              // a nearest neighbor in the set to p; null if set is empty
}