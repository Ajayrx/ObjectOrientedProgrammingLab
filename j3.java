//Program to take an integer input from user and print on the screen

import java.util.*;

class j3 {

    public static void main(String args[])

    {
        int a;
        Scanner buf = new Scanner(System.in);
        System.out.print("Enter value of a :");
        a = buf.nextInt();
        System.out.println("Value of a:" + a);
        buf.close(); // added to fix resource leak: 'scanner'
    }

}