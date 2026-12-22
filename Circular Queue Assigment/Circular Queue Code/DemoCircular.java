package Assigments;

import java.util.Scanner;

public class DemoCircular {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Queue Capacity: ");
        int capacity = input.nextInt();

        while (capacity <= 0) {
            System.out.print("Enter a positive capacity: ");
            capacity = input.nextInt();
        }

        circularQueue cq = new circularQueue(capacity);

        int choice, value;

        do {
            System.out.println(" Circular Queue ");
            System.out.println("1 Insert Element");
            System.out.println("2 Delete Element");
            System.out.println("3 Display Queue");
            System.out.println("4 Search Element");


            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            //
            if (choice == 1) {
                System.out.print("Enter Value: ");
                value = input.nextInt();
                cq.enqueue(value);
            } else if (choice == 2) {
                cq.dequeue();
            } else if (choice == 3) {
                cq.Display();
            } else if (choice == 4) {
                System.out.print("Enter Value to Search: ");
                value = input.nextInt();
                cq.search(value);

            } else {
                System.out.println("Invalid Choice");
            }

        } while (choice != 4);

    }
}