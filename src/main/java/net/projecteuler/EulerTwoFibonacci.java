package net.projecteuler;

import java.util.ArrayList;

public class EulerTwoFibonacci {
    public static int MAX_VALUE = 4000000;

    public static void main(String[] args) {
        ArrayList<Integer> fibonacciRaw = getFibonacci();
        showIntList(fibonacciRaw);

        ArrayList<Integer> fibonacciEven = getEvenNumbers(fibonacciRaw);
        showIntList(fibonacciEven);
    }

    public static ArrayList<Integer> getFibonacci() {
        ArrayList<Integer> fibonacci = new ArrayList<>();
        boolean isLooping = true;
        fibonacci.add(0, 1);
        fibonacci.add(1, 2);

        for (int i = 2; isLooping ; i++){
            int temp = (fibonacci.get(i - 1) + fibonacci.get(i - 2)); // add the two prior values and store it in a temp variable
            fibonacci.add(temp); // Add the sum to the ArrayList

            if (fibonacci.getLast() > MAX_VALUE){
                fibonacci.remove(fibonacci.getLast());
                isLooping = false;
            }
        }

        return fibonacci;
    }

    public static ArrayList<Integer> getEvenNumbers(ArrayList<Integer> numbers) {
        for (int i = 0; i < numbers.size(); i++){
            if (numbers.get(i) % 2 != 0 ){
                numbers.remove(i);
                i--;
            }
        }
        return numbers;
    }

    public static void showIntList(ArrayList<Integer> list){
        for (int i = 0; i < list.size(); i++){
            System.out.print(list.get(i));
            if (i != list.size() - 1) System.out.print(", ");
        }
        System.out.println();
    }
}
