/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.myqueue;

/**
 *
 * @author Al Jazeera
 */
public class MyQueue {

    int[] queue = new int[5];
    int front = 0;
    int rear = -1;

    // add (enqueue)
    void add(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue is full");
        } else {
            rear++;
            queue[rear] = value;
        }
    }

    // remove (dequeue)
    void remove() {
        if (front > rear) {
            System.out.println("Queue is empty");
        } else {
            front++;
        }
    }

    // display
    void display() {
        if (front > rear) {
            System.out.println("Queue is empty");
        } else {
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();

        q.add(10);
        q.add(20);
        q.add(30);

        q.display();   // 10 20 30

        q.remove();

        q.display();   // 20 30
    }
}
