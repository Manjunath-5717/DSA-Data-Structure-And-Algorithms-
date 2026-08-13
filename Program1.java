package com.dsa;
//implementation stack using Array

public class Program1 
{
private int[] arr;
private int top;
private int capacity;

public Program1(int size) {
	arr=new int[size];
	top=-1;
	capacity=size;
}
	//push
	public void push(int x) {
		if(top==capacity-1) {
			System.out.println("stcak overflow! cannot push"+ x);
			return;
		}
		top++;
		arr[top]=x;
		System.out.println("pushed "+x);
	}
	//pop
	public int pop() {
		if(isEmpty()) {
			System.out.println("stack is underflow! stack is empty");
			return -1;
		}
		int poppedvalue=arr[top];
		top--;
		return poppedvalue;
	}
	
	//peek()
	public int peek() {
		if(isEmpty()) {
			System.out.println("stack is empty ");
			return-1;
		}
		return arr[top];
	}
	
	//isEmpty
	public boolean isEmpty() {
		return arr[top]==-1;
	}
	public static void main(String[] args) {
		Program1 p1=new Program1(5);
		p1.push(10);
		p1.push(20);
		p1.push(30);
		p1.push(40);
		
		System.out.println("the top element is "+ p1.peek());
		System.out.println("popped elemnt "+ p1.pop());
		System.out.println("the top elemnt is "+ p1.peek());
	}
}
