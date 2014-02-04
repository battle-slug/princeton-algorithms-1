package com.demshin.algorithms1;

public class KdTree {
    private int N;
    private Node tree;
    
    public static void main(String[] args) {
//      String filename = args[0];
      In in = new In("/Users/alex/Downloads/kdtree/circle10000.txt");

//      StdDraw.show(0);

      // initialize the two data structures with point from standard input
      
      KdTree kdtree = new KdTree();
      while (!in.isEmpty()) {
          double x = in.readDouble();
          double y = in.readDouble();
          Point2D p = new Point2D(x, y);
          kdtree.insert(p);
          

      }
      StdOut.println(kdtree.size());
     // StdOut.println(kdtree.size2());
      

 //     RectHV rect1 = new RectHV(0, 0, 1 , 1);
 //     for (Point2D p: kdtree.range(rect1)){
 //         p.draw();
 //         StdOut.println(p);
//          if (kdtree.contains(p)) {
//              System.out.println("yes");
//              }
//              else {System.out.println("no");}
//      }
//      kdtree.draw();
//      if (kdtree.contains(new Point2D(0.206107, 0.095492)) ) {
//      System.out.println("yes");
//      }
//      else {System.out.println("no");}
////      StdDraw.show(0);
    }
    //private int size = 0;
//    public Point2D nearest(Point2D p) {
//        return size2(p, tree, null, 100);
//    }
//    private Point2D size2(Point2D p, Node tree, Point2D nearest1, double dist1) {
//        if (tree == null) return nearest1;
//        double dist = dist1;
//        Point2D nearest = nearest1;
//        if (tree.p().distanceSquaredTo(p) < dist) { 
//            dist = tree.p().distanceSquaredTo(p);
//            nearest = tree.p();
//        }
//        
//        if (tree.lb != null) {
//            
//            size2(p, tree.lb, nearest, dist);
//            
//        }
//        if (tree.rt != null) {
//            
//            size2(p, tree.rt, nearest, dist);
//        }
//        return nearest;
//    }
    
    private static class Node  {
        private Point2D p;      // the point
        private RectHV rect;    // the axis-aligned rectangle corresponding to this node
        private Node lb;        // the left/bottom subtree
        private Node rt;        // the right/top subtree
        private boolean vert;
        
        private Node(Point2D p, Node lb, Node rt, RectHV rect, boolean vert) {
            this.p = p;
            this.lb = lb;
            this.rt = rt;
            this.rect = rect;
            this.vert = vert;
 //           StdOut.println("Inserting new node. " + p);

        }
        public Node lb() { return lb; }
        public Node rt() { return rt; }
        public boolean vert() { return vert; }
        public Point2D p() { return p; }
        public RectHV rect() { return rect; }
        
    }

    public KdTree() {
        N = 0;// construct an empty set of points
        //tree = new Node(null, null, null);
    }
    
//    public KdTree(Point2D p, Node lb, Node rt) {
//        N = 0;// construct an empty set of points
//        tree = new Node(p, lb, rt);
//    }
    
    public boolean isEmpty() {
        return N == 0;// is the set empty?
    }
    
    public int size() {
        return N;// number of points in the set
    }


    
    public void insert(Point2D p) {
        if (p == null) throw new NullPointerException();
        
        if (tree == null) {
            tree = new Node(p, null, null, new RectHV(0, 0, 1, 1), true);
            
            N++;
        }
        else {
        tree = Put(tree, p, true, new RectHV(0, 0, 1, 1));
        
        }// add the point p to the set (if it is not already in the set)
        
    }
    private Node Put(Node tree, Point2D p, boolean vert, RectHV rect) {
        
        if (tree == null) {
            tree = new Node(p, null, null, rect, vert);
            N++;
//            StdOut.println("Inserting new node. " + p + N);
        }
        if (tree.vert() == true) {
            int cmp = Point2D.X_ORDER.compare(p, tree.p());
            if      (cmp < 0) tree.lb  = Put(tree.lb(),  p, !tree.vert(), new RectHV(tree.rect().xmin(), tree.rect().ymin(), tree.p().x(), tree.rect().ymax()));
            else if (cmp > 0) tree.rt = Put(tree.rt(),  p, !tree.vert(), new RectHV(tree.p().x(), tree.rect().ymin(), tree.rect().xmax(), tree.rect().ymax()));
            else if (Point2D.Y_ORDER.compare(p, tree.p()) != 0) tree.rt = Put(tree.rt(),  p, !tree.vert(), new RectHV(tree.p().x(), tree.rect().ymin(), tree.rect().xmax(), tree.rect().ymax())); 

        }
        else if (tree.vert() == false){
            int cmp = Point2D.Y_ORDER.compare(p, tree.p());
            if      (cmp < 0) tree.lb  = Put(tree.lb(),  p, !tree.vert(), new RectHV(tree.rect().xmin(), tree.rect().ymin(), tree.rect().xmax(), tree.p().y()));
            else if (cmp > 0) tree.rt = Put(tree.rt(),  p, !tree.vert(), new RectHV(tree.rect().xmin(), tree.p().y(), tree.rect().xmax(), tree.rect().ymax()));
            else if (Point2D.X_ORDER.compare(p, tree.p()) != 0) tree.rt = Put(tree.rt(),  p, vert, new RectHV(tree.rect().xmin(), tree.p().y(), tree.rect().xmax(), tree.rect().ymax()));
//            else if (Point2D.X_ORDER.compare(p, tree.p()) < 0) tree.lb = Put(tree.lb(),  p, vert, new RectHV(tree.rect().xmin(), tree.p().y(), tree.rect().xmax(), tree.rect().ymax()));
        }
        return tree;
    }
    
//    private Node hPut(Node tree, Point2D p) {
//        int cmp = Point2D.Y_ORDER.compare(p, tree.p);
//        if      (cmp < 0) tree.lb  = vPut(tree.lb,  p);
//        else if (cmp > 0) tree.rt = vPut(tree.rt,  p);
//        else {
//            tree.p   = p;
//            tree.rect = new RectHV();
//        }
//        return tree;
//    }
    

    
    public boolean contains(Point2D p) {
        // does the set contain the point p?
        if (p == null) throw new NullPointerException();
        if (tree == null) return false;
        return Get(tree, p).equals(p);
    }
    
    private Point2D Get(Node tree, Point2D p) {
        if (tree.vert() == true) {
        int cmp = Point2D.X_ORDER.compare(p, tree.p());
        if      (cmp < 0 && tree.lb() != null) return Get(tree.lb(),  p);
        else if (cmp > 0 && tree.rt() != null) return Get(tree.rt(),  p);
        else if (Point2D.Y_ORDER.compare(p, tree.p()) != 0 && tree.rt() != null) return Get(tree.rt(),  p);
        else {
        return tree.p();
        }
        }
        else {
        int cmp = Point2D.Y_ORDER.compare(p, tree.p());
        if      (cmp < 0 && tree.lb() != null) return Get(tree.lb(),  p);
        else if (cmp > 0 && tree.rt() != null) return Get(tree.rt(),  p);
        else if (Point2D.X_ORDER.compare(p, tree.p()) != 0 && tree.rt() != null) return Get(tree.rt(),  p);
        else {
        return tree.p();
        }
        }
    }

    public void draw() {
        //StdDraw.show(0);
        draw(tree);// draw all of the points to standard draw
       // StdDraw.show(0);
    }
    private void draw(Node tree) {
       
        if (tree.vert == true) {
            
//            StdDraw.setPenRadius(.03);
//            StdDraw.setPenColor(StdDraw.BLACK);
            tree.p().draw();
//            StdDraw.setPenRadius(.01);
            StdDraw.setPenColor(StdDraw.RED);
            StdDraw.line(tree.p().x(), tree.rect().ymin(), tree.p().x(), tree.rect().ymax());
        }
        else {
//            StdDraw.setPenRadius(.03);
            tree.p().draw();
          
//            StdDraw.setPenRadius(.01);
            StdDraw.setPenColor(StdDraw.BLUE);
            StdDraw.line(tree.rect().xmin(), tree.p().y(), tree.rect().xmax(), tree.p().y());
            
        }
        if (tree.lb() != null) draw(tree.lb());
        if (tree.rt() != null) draw(tree.rt());
    }
    
    public Iterable<Point2D> range(RectHV rect)  {
        Stack<Point2D> stack = new Stack<Point2D>();
        range1(tree, rect, stack);
        return stack;
    }   // all points in the set that are inside the rectangle
    
    private void range1(Node tree, RectHV rect, Stack<Point2D> stack) {
        if (tree == null) return;
        if (rect.contains(tree.p())) {
            stack.push(tree.p());
        }
        if (tree.vert() == true) {
            
            if (rect.xmax() < tree.p().x() && rect.xmin() < tree.p().x()) range1(tree.lb(), rect, stack);
            else if (rect.xmax() > tree.p().x() && rect.xmin() > tree.p().x()) range1(tree.rt(), rect, stack);
            else {
                range1(tree.lb(), rect, stack);
                range1(tree.rt(), rect, stack);
            }
        }
        if (tree.vert() == false) {
            
            if (rect.ymax() < tree.p().y() && rect.ymin() < tree.p().y()) range1(tree.lb(), rect, stack);
            else if (rect.ymax() > tree.p().y() && rect.ymin() > tree.p().y()) range1(tree.rt(), rect, stack);
            else {
                range1(tree.lb(), rect, stack);
                range1(tree.rt(), rect, stack);
            }
        }
    }
    public Point2D nearest(Point2D p)    {
        Point2D result;
        result = nearest1(p, tree, 1, null);
        return result;
    }            // a nearest neighbor in the set to p; null if set is empty
    
    private Point2D nearest1(Point2D p, Node tree, double dist1, Point2D nearest1) {
        if (tree == null) return nearest1;
        double dist = dist1;
        Point2D nearest = nearest1;
        if (tree.p().distanceSquaredTo(p) < dist) { 
            dist = tree.p().distanceSquaredTo(p);
            nearest = tree.p();
        }
        
        if (tree.vert() == true) {
            if (p.x() < tree.p().x() && tree.lb() != null) nearest = nearest1(p, tree.lb(), dist, nearest);
            if (p.x() >= tree.p().x() && tree.rt() != null) nearest = nearest1(p, tree.rt(), dist, nearest);
        }
        if (tree.vert() == false) {
            if (p.y() < tree.p().y() && tree.lb() != null) nearest = nearest1(p, tree.lb(), dist, nearest);
            if (p.y() >= tree.p().y() && tree.rt() != null) nearest = nearest1(p, tree.rt(), dist, nearest);
        }
        return nearest;
    }
}
