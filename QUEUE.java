package com.dsa;

public class QUEUE {
	private int[] arr;
	private int front;
	private int rear;
	private int count;
	private int capacity;
	
	public QUEUE(int size) {
		arr=new int[size];
		capacity=size;
		front=0;
		rear=0;
		count=0;
	}
	
	//1.enqueue(offer):
	public void enqueue(int x) {
		if(count==capacity) {
			System.out.println("quue is overflow! cannot enqueue "+ x);
			return;
			
		}
		arr[rear]=x;
		rear=(rear+1) %capacity;
		count++;
		System.out.println("Enqueued "+ x);
	}
	public int dequue() {
		if(isEmpty()) {
			System.out.println("queue is underflow ! queue is empty");
		    return -1;
		}
		int removevalue=arr[front];
		front=(front+1)%capacity;
		count--;
		return removevalue;
		
	}
	//peek()
	public int peek() {
		if(isEmpty()) {
			System.out.println("Queue is empty ");
			return -1;
		}
		return arr[front];
	}
	public boolean isEmpty() {
		return count==0;
	}
	
	public static void main(String[] args) {
		QUEUE q=new QUEUE(5);
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		
		System.out.println("top elemnet  "+q.peek());
		System.out.println("empty or not "+ q.isEmpty());
		System.out.println("deleting an element "+ q.dequue());

		System.out.println("top elemnet  "+ q.peek());
	}

}
