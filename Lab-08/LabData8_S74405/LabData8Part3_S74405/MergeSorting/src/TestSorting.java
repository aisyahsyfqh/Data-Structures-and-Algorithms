/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Random;

public class TestSorting {

    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100000) + 1; // range 1 - 100000
        }
        return arr;
    }

    public static void main(String[] args) {

        // class name = MergeSorting
        MergeSorting ms = new MergeSorting();

        int[] set1 = generateRandomArray(100);
        int[] set2 = generateRandomArray(1000);
        int[] set3 = generateRandomArray(10000);

        long start, end;

        // Set 1
        start = System.currentTimeMillis();
        ms.MergeSorting(set1, 0, set1.length - 1); // method name MATCH
        end = System.currentTimeMillis();
        System.out.println("Set 1 (100): " + (end - start) + " ms");

        // Set 2
        start = System.currentTimeMillis();
        ms.MergeSorting(set2, 0, set2.length - 1);
        end = System.currentTimeMillis();
        System.out.println("Set 2 (1000): " + (end - start) + " ms");

        // Set 3
        start = System.currentTimeMillis();
        ms.MergeSorting(set3, 0, set3.length - 1);
        end = System.currentTimeMillis();
        System.out.println("Set 3 (10000): " + (end - start) + " ms");
    }
}
