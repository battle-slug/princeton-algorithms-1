package com.demshin.algorithms1;
import java.util.Arrays;


public class Fast {
    private static final int MIN_AMOUNT_OF_POINTS = 4; // minimum set of points to draw a lone
    
    public static void main(String[] args) {
        drawing();
        String filename = args[0];    // reads the input
        //In in = new In("/Users/alex/Downloads/collinear/vertical5.txt");
        In in = new In(filename);
        int N = in.readInt();
        Point[] array = new Point[N];
        for (int i = 0; i < N; i++) {
            int x = in.readInt();
            int y = in.readInt();
            array[i] = new Point(x, y); // stops reading the input
            array[i].draw();
        }

        Arrays.sort(array);
        for (int i = 0; i < array.length-1; i++) {
            //System.out.println("____________________");
            Point[] array2 = new Point[array.length];
            for (int q = 0; q < array.length; q++) {
                array2[q] = array[q];
            }
            Arrays.sort(array2, array[i].SLOPE_ORDER);
            int k = 0;
            int init = 0; 
            double anotherSlope = array[i].slopeTo(array2[init]);
           
            do {
                
            do {
                //System.out.println(array[i].slopeTo(array2[k]));
                k++;
                if (k == array2.length) {
                    
                    break; 
                }
            } while (array[i].slopeTo(array2[k]) == anotherSlope);
            //System.out.println(anotherSlope);
            if (k - init >= MIN_AMOUNT_OF_POINTS-1) {
                Arrays.sort(array2, init, k-1);
                
                if (array[i].compareTo(array2[init]) < 0) {
                    array[i].drawTo(array2[k-1]);
                    System.out.print(array[i] + " -> ");
                    for (int w = init; w < k-1; w++) {
                        System.out.print(array2[w] + " -> ");
                    }
                    System.out.println(array2[k-1]);
                }
                
            }
            init = k-1;
            anotherSlope = array[i].slopeTo(array2[init]);
            //System.out.println(anotherSlope);
            } while (init < array2.length-MIN_AMOUNT_OF_POINTS+2);
        }
        StdDraw.show(0);
            
            
    }
    private static void drawing() { // scale the canvas
        StdDraw.setXscale(0, 32768);
        StdDraw.setYscale(0, 32768);
        StdDraw.show(0);
    }
//    private static void drawSegment(Point[] array) { // draw a segment
//        array[0].drawTo(array[array.length-1]);
//    }
//    private static void printSegment(Point[] array) { // prints coordinates of each point in the segment
//        for (int i = 0; i < array.length-2; i++) {
//            System.out.println(array[i] + " -> ");
//        }
//        System.out.println(array.length-1);
//    }
    
    
}
