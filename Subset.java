package com.demshin.algorithms1;

public class Subset {

    public static void main(String[] args) {
    	// TODO Auto-generated method stub
    	RandomizedQueue<String> newQueue = new RandomizedQueue<String>();
    	int k = Integer.parseInt(args[0]);
    	while (!StdIn.isEmpty()) {
    		String item = StdIn.readString();
            newQueue.enqueue(item);
			
		}
		while (k > 0) {
			StdOut.println(newQueue.dequeue());
			k--;
		}
		return;

	}

}
