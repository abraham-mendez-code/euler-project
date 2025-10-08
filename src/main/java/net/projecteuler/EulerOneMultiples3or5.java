package main.java.net.projecteuler;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class EulerOneMultiples3or5 {
    public static void main(String[] args) {
        System.out.println("Input a non-negative number: ");
        int input = getInput();

        if (input > -1) {
            int output = getSum(input);
            System.out.println(output);
            }
        else {
            System.out.println(0);
        }
    }

    public static int getInput() {
        Scanner scanner = new Scanner(System.in); // Create new scanner to read user input
        int number = scanner.nextInt(); // Only read and store integer values

        return number;
    }

    public static int getSum(int maxNumber) {
        int[] numberList = new int[maxNumber];
        int sum = 0;

        for (int i = 0; i < numberList.length; i++) { // Get all positive numbers BELOW the max value 0 through ...
            numberList[i] = i; //
            if (numberList[i] % 3 == 0 || numberList[i] % 5 == 0) { // Check if
                System.out.println(numberList[i]);
                sum += numberList[i];
            }
        }

        return sum;
    }
}
