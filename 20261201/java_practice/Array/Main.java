package java_practice.Array;

public class Main {
    public static void main(String[] args) {
        // int[] numbers = {1, 2, 3, 4, 5};
        int[] numbers = {65, 82, 91, 48, 76};
        int sum = 0;
        int ave =0;
        int max = 0;
        int min = 0;
        for (int number : numbers) {
            sum += number;
        }
        ave = sum / numbers.length;
        max = numbers[0];
        min = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }
        }
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + ave);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
