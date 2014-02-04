package com.demshin.algorithms1;


import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {
   private int N;
   private Item[] array;
   public RandomizedQueue() {
       array = (Item[]) new Object[1];
	   N = 0;
   }          // construct an empty randomized queue
   public boolean isEmpty() {
	   return N == 0;
   }          // is the queue empty?
   public int size()        {
	   return N;
   }         // return the number of items on the queue
   public void enqueue(Item item) {
	   if (item == null) throw new NullPointerException();
	   if (N == 0) { array[N] = item;
	      N++;
	   }
	   else  {
	   int numberOfChanged = StdRandom.uniform(N);
	   Item oldItem = array[numberOfChanged];
	   array[N] = oldItem;
	   array[numberOfChanged] = item;
	   N++;
	   }
	    
	   resize();
	   
   }     // add the item
   
   private void resize() {
		   if (N > 0 && N <= array.length/4) {
		      Item[] newArray = (Item[]) new Object[array.length/2];
		      for (int count = 0; count < newArray.length; count++) {
			     newArray[count] = array[count];
		      }
		      array = newArray;
		   }
		   if (N == array.length) {
			   Item[] newArray = (Item[]) new Object[array.length*2];
			   for (int count = 0; count < array.length; count++) {
				     newArray[count] = array[count];
			   }
			   array = newArray;
		   }
   }
   
   public Item dequeue()          {
	   if (N == 0) throw new NoSuchElementException();
	   Item item = array[N-1];
	   array[N-1] = null;
	   N--;
	   resize();
	   return item;   
   }   // delete and return a random item
   
   public Item sample()           {
	   if (N == 0) throw new NoSuchElementException();
	   return array[StdRandom.uniform(N)];
   }    // return (but do not delete) a random item
   public Iterator<Item> iterator() {
	  return new ListIterator();
	   
   }  // return an independent iterator over items in random order
   private class ListIterator implements Iterator<Item> {
	   private int pos;
	   private int[] rand;
	   
	   public ListIterator() {
	       pos = 0;
	       rand = new int[N];
           for (int as = 0; as < N; as++) {
              rand[as] = as;
	       }   
           StdRandom.shuffle(rand);
           for (int sa : rand) {
           }
	   }
	   
	   public boolean hasNext() {
		   return pos < N;
	   }
	   public Item next() {
		   if (!hasNext()) throw new NoSuchElementException();
//		   if (array[pos+1] == null)  
		   Item ret = array[rand[pos]];
		   pos++;
		   return ret;
		   
	   }
	   public void remove() {
		   throw new UnsupportedOperationException();
	   }
   }
   
   public static void main(String[] args) {
		RandomizedQueue<String> q = new RandomizedQueue<String>();
       while (!StdIn.isEmpty()) {
           String item = StdIn.readString();
           if (item.equals("r")) 
        	   for (String qq : q) {
        		   if (qq != null) StdOut.println(qq+ " "); 
        	   }
           else q.enqueue(item);
       }
       StdOut.println("(" + q.size() + " left on RQ)");
       }
}
