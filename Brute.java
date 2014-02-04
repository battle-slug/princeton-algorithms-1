package com.demshin.algorithms1;

public class Brute {
    public static void main(String[] args) {
        String filename = args[0];    // reads the input
        //In in = new In("/Users/alex/Downloads/collinear/vertical5.txt");
        In in = new In(filename);
    int N = in.readInt();
    Point[] array = new Point[N];
    StdDraw.setXscale(0, 32768);
    StdDraw.setYscale(0, 32768);
    StdDraw.show(0);
    for (int i = 0; i < N; i++) {
        int x = in.readInt();
        int y = in.readInt();
        array[i] = new Point(x, y);
        array[i].draw();
    }
    Point[] decision = new Point[4];
    for (int pa = 0; pa < array.length; pa++) {
        Point a = array[pa];
        for (int pb = pa+1; pb < array.length; pb++) {
            Point b = array[pb];
            for (int pc = pb+1; pc < array.length; pc++) {
                Point c = array[pc];
                if (a != b && a != c && a.slopeTo(b) == a.slopeTo(c)) {
                for (int pd = pc+1; pd < array.length; pd++) {
                    Point d = array[pd];
                    if (d != b && b != c && a != d && c != d && a.slopeTo(b) == c.slopeTo(d)) { 
                        decision[0] = a;
                        decision[1] = b;
                        decision[2] = c;
                        decision[3] = d;
                        int i = 0;
                        while (i < 4) {
                            if (i == 0 || decision[i-1].compareTo(decision[i]) < 0) { i++; }
                            else {
                                Point tmp = decision[i];
                                decision[i] = decision[i-1];
                                decision[i-1] = tmp;
                                i--;
                            }
                        }
                        System.out.println(decision[0] + " -> " + decision[1] + " -> " + decision[2] + " -> " + decision[3]);
                        decision[0].drawTo(decision[3]);
                        StdDraw.show(0);
                    }
                }
                }
            }
        }
    }
}
}
