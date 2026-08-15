//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1");

        // 1. Целочисленный массив с помощью new
        int[] numbers = new int[]{1, 2, 3};
        System.out.println(Arrays.toString(numbers));

        // 2. Массив для хранения трёх дробных чисел
        double[] fractions = {1.57, 7.654, 9.986};
        System.out.println(Arrays.toString(fractions));

        // 3. Произвольный массив (например, массив строк)
        String[] fruits = new String[]{"apple", "banana", "orange"};
        System.out.println(Arrays.toString(fruits));

        System.out.println("task 2");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i != numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < fractions.length; i++) {
            System.out.print(fractions[i]);
            if (i != fractions.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < fruits.length; i++) {
            System.out.print(fruits[i]);
            if (i != fruits.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("Task 3");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = fractions.length - 1; i >= 0; i--) {
            System.out.print(fractions[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = fruits.length - 1; i >= 0; i--) {
            System.out.print(fruits[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("Task 4");

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) { // если число нечетное
                numbers[i] += 1;      // делаем его четным
            }
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i != numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        // homework is end
    }
}