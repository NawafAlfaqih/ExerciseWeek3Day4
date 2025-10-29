package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Q1 Test
        System.out.println("------------ Q1 Test ------------");
        Book b1 = new Book("Atomic Habits", 15.5, "David");
        Movie m1 = new Movie("Interstellar", 20, "Nolan");

        System.out.println("The price of "+b1.getName()+" after discount: "+b1.getDiscount());
        System.out.println("The price of "+m1.getName()+" after discount: "+m1.getDiscount());

        //Q2 Test
        System.out.println("------------ Q2 Test ------------");
        Scanner input = new Scanner(System.in);

        MovablePoint mp = new MovablePoint(0, 0, 0, 0);
        do {
            System.out.println();
            System.out.print("Set 'x' Moving Speed: ");
            int xSpeed = input.nextInt();
            mp.setxSpeed(xSpeed);
            System.out.println("Move to:");
            System.out.println("1. Right");
            System.out.println("2. Left");
            System.out.print("Choose - > ");
            if (input.nextInt() == 1)
                mp.moveRight();
            else
                mp.moveLeft();


            System.out.print("Set 'y' Moving Speed: ");
            int ySpeed = input.nextInt();
            mp.setySpeed(ySpeed);
            System.out.println("Move to:");
            System.out.println("1. Up");
            System.out.println("2. Down");
            System.out.print("Choose - > ");
            if (input.nextInt() == 1)
                mp.moveUp();
            else
                mp.moveDown();

            System.out.println(mp);

            System.out.print("To continue enter 0, or enter any number to exit: ");
        }while (input.nextInt() == 0);

    }
}