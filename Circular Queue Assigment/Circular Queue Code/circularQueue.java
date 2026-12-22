package Assigments;

import java.lang.foreign.ValueLayout;

public class circularQueue {
    int[] queue;
    int front, rear,size;
    //Capacity
    circularQueue(int capacity){
        queue=new int [capacity];
        size=capacity;
        front= -1;
        rear= -1;
    }
    //Check IsEmpty
    boolean isEmpty(){
        return front ==-1;
    }
    //check Full Queue
    boolean isFull(){
        return (rear+1) % size == front;
    }
    //insert
    //enqueue/ add
    public void enqueue(int Value){
        if (isFull()){
            System.out.println("Queue is Full");
            return;
        }
        if(isDuplicate(Value)){
            System.out.println("Duplicate value");
            return;
        }
        if (isEmpty()){
            front=0;
        }
        rear=(rear+1)%size;
        queue[rear]= Value;
        System.out.println(" The Value Is : " + Value);
    }
    //Dequeue
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Removed: " + queue[front]);

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }
    //Display
    public void Display(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return;
        }
        System.out.println("Queue Elements : ");
        int i=front;
        while(true){
            System.out.println(queue[i]+ " ");
            if(i==rear){
                break;
            }
            i=(i+1)%size;
        }
    }

    //Search
    public void search(int Value) {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        if (isDuplicate(Value)) {
            System.out.println(Value + " is Found");
        } else {
            System.out.println(Value + " is Not Found");
        }
    }

    //checking Duplicate
    boolean isDuplicate(int Value){
        if(isEmpty()){
            return false;
        }
        int i = front;
        while(true){
            if (queue[i] == Value){
                return true;
            }
            if (i == rear){
                break;
            }
            i = (i+1)% size;
        }
        return false;
    }
}
