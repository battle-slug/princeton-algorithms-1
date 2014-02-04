package com.demshin.algorithms1;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item>

{
	private int N; //Size
	private Node first, last;
	
	public Deque() {
		first = null;
		last = null;
		N = 0;
		//assert check();
	}                     // construct an empty deque
	

	public static void main(String[] args) {
		Deque<String> q = new Deque<String>();
        while (!StdIn.isEmpty()) {
            String item = StdIn.readString();
            if (item.equals("al")) 
                q.addLast(item);
            else if (item.equals("rf"))
                StdOut.println(q.removeFirst()+ " ");
            else if (item.equals("af"))
                q.addFirst(item);
            else if (item.equals("rl")) 
                StdOut.println(q.removeLast()+ " "); 
        }
        StdOut.println("(" + q.size() + " left on Deque)");
        }
	
	

//    private boolean check() {
//        if (N == 0) {
//            if (first != null) return false;
//            if (last  != null) return false;
//        }
//        else if (N == 1) {
//            if (first == null || last == null) return false;
//            if (first != last)                 return false;
//            if (first.next != null)            return false;
//        }
//        else {
//            if (first == last)      return false;
//            if (first.next == null) return false;
//            if (last.next  != null) return false;
//
//            // check internal consistency of instance variable N
//            int numberOfNodes = 0;
//            for (Node x = first; x != null; x = x.next) {
//               numberOfNodes++;
//            }
//            if (numberOfNodes != N) return false;
//
//            // check internal consistency of instance variable last
//            Node lastNode = first;
//            while (lastNode.next != null) {
//               lastNode = lastNode.next;
//            }
//            if (last != lastNode) return false;
//        }
//
//        return true;
//    } 
	
	private class Node {
	   private Item item;
	   private Node next;
	   private Node prev;
	   
	}
	
	public boolean isEmpty() { // is the deque empty?
	   return first == null;
	} 
	public int size() { // return the number of items on the deque
		return N;
	}                  
	public void addFirst(Item item) { // insert the item at the front
		if (item == null)
            throw new java.lang.NullPointerException();
		Node oldfirst = first;
		first = new Node();
		first.item = item;
		if (isEmpty()) {
		   first.next = null;
		   first.prev = null; 
		}
		else if (N > 0) { first.next = oldfirst;
		   first.prev = null;
		   oldfirst.prev = first; }
		else last = first;
		N++;
		//assert check();
	}    
	public void addLast(Item item) {  // insert the item at the end
		
		if (item == null)
            throw new java.lang.NullPointerException();
		 Node oldLast = last;
	        last = new Node();
	        last.item = item;
	        if (isEmpty())
	            last.prev = null;
	        else
	        {
	            last.prev = oldLast;
	            oldLast.next = last;
	        }
	        last.next = null;
	        ++N;
	        if (N == 1)
	            first = last;
		//assert check();
	}    
	public Item removeFirst() { // delete and return the item at the front
	   if (isEmpty()) throw new NoSuchElementException("Stack underflow");
	   
	   Item item = first.item;
       if (N > 1)
       {
           first = first.next;
           first.prev = null;
       }
       else
       {
           first = null;
           last = null;
       }
       --N;
       return item;
	}          
	public Item removeLast() { // delete and return the item at the end
		if (isEmpty()) throw new NoSuchElementException("Stack underflow");
		   Item item = last.item;
		   last.item = null;
		   if (N > 1)
	        {
	            last = last.prev;
	            last.next = null;
	        }
	        else
	        {
	            last = null;
	            first = null;
	        }
		   N--;
		   //assert check();
		   return item;
	}           
	      
	
	public Iterator<Item> iterator() { // return an iterator over items in order from front to end
		return new ListIterator();
	}
	private class ListIterator implements Iterator<Item> {
		private Node current = first;
		public boolean hasNext() { return current != null; }
		public void remove() { throw new UnsupportedOperationException(); }
		public Item next() {
			if (!hasNext()) throw new NoSuchElementException(); 
			Item item = current.item;
			current = current.next;
			return item;
			
		}
		
		
	}
	

}
