package com.demshin.algorithms1;




public class Board {
    
    private int[][] array;
    
    public Board(int[][] blocks) {
        array = copy2dArray(blocks);
    }           // construct a board from an N-by-N array of blocks
                                           // (where blocks[i][j] = block in row i, column j)
    private int[][] copy2dArray(int[][] blocks) {
        int len = blocks.length;
        int[][] resArray = new int[len][len];
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                resArray[i][j] = blocks[i][j];
            }
        }
        return resArray;
    }
    
    private int[][] swap(int[][] blocks, int i, int j, int i2, int j2) {
        int len = blocks.length;
        int temp = 0;
        int[][] resArray = copy2dArray(this.array);
        temp = resArray[i][j];
        resArray[i][j] = resArray[i2][j2];
        resArray[i2][j2] = temp;
        return resArray;
    }
    
    public int dimension() {
        return this.array.length;
    }                 // board dimension N
    
    public int hamming() {
        int standart = 1;
        int len = this.array.length;
        int count = 0;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (this.array[i][j] != standart) count++;
                standart++;
            }
        }
        return count - 1;
    }                  // number of blocks out of place
    
    public int manhattan() {
        int manhattanSum = 0;
        int len = dimension();
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                int currentBlock = array[i][j];
                if (currentBlock == 0) {
                    continue;
                }
                int realI = (currentBlock - 1)  / len;
                int realJ = (currentBlock - 1) % len;
                manhattanSum += (Math.abs(realI - i) + Math.abs(realJ - j));
                
            }
        }
        
        return manhattanSum;
    }                // sum of Manhattan distances between blocks and goal
    
    public boolean isGoal() {
        int len = dimension(); 
        if (array[len-1][len-1] != 0 || hamming() != 0) return false;
        return true;
       
    }               // is this board the goal board?
    
    public Board twin() {
        if (dimension() < 2) {
            return new Board(array);
        }
        int[][] twinArray = copy2dArray(this.array);
        int len = twinArray.length;
        int i = 0;
        int j = 0;
        int previous = array[0][0];
        cycle1:
        for (i = 0; i < len; i++) {
            for (j = 0; j < len; j++) {
                if (previous != 0 && twinArray[i][j] != 0 && j != 0) {
                    twinArray[i][j-1] = twinArray[i][j];
                    twinArray[i][j] = previous;
                    break cycle1;
                }
                previous = twinArray[i][j];
            }
        }
        return new Board(twinArray); 
    }                   // a board obtained by exchanging two adjacent blocks in the same row
    
    public boolean equals(Object y) {
        if (y == this) return true;
        if (y == null) return false;
        if (y.getClass() != this.getClass()) return false;
        Board that = (Board) y;
        int len = dimension();
        if (this.dimension() != that.dimension()) return false;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (this.array[i][j] != that.array[i][j]) return false;
            }
        }
        
        
        return true;
    }        // does this board equal y?
    public Iterable<Board> neighbors() {
        Stack<Board> stack = new Stack<Board>();
        int len = dimension();
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                if (array[i][j] == 0) {
                    if (i-1 >= 0) {
                        stack.push(new Board(swap(array, i-1, j, i, j)));
                    }
                    if (i+1 < len) {
                        stack.push(new Board(swap(array, i+1, j, i, j)));
                    }
                    if (j-1 >= 0) {
                        stack.push(new Board(swap(array, i, j-1, i, j)));
                    }
                    if (j+1 < len) {
                        stack.push(new Board(swap(array, i, j+1, i, j)));
                    }
                }
            }
            
        }
        return stack;
        
  
    }     // all neighboring boards
    public String toString() {
        int dimension = dimension(); 
        StringBuilder s = new StringBuilder();
        s.append(dimension + "\n");
        for (int row = 0; row < dimension; row++) {
            for (int col = 0; col < dimension; col++) {
                s.append(String.format("%2d ", array[row][col]));
            }
            s.append("\n");
        }
        return s.toString();
    }              // string representation of the board (in the output format specified below)
}
