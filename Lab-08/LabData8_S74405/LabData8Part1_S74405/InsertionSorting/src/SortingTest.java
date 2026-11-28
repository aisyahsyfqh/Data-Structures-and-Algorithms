/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

public class SortingTest {

    public static void main(String[] args) {

        testSorting(100);
        testSorting(1000);
        testSorting(10000);
    }

    // Method untuk test sorting
    public static void testSorting(int size) {

        // Generate random numbers
        int[] original = generateRandomArray(size);

        // Copy array untuk setiap sorting
        int[] insertionArray = original.clone();
        int[] selectionArray = original.clone();

        System.out.println("Data Size: " + size);

        // Insertion Sort timing
        long startTime = System.currentTimeMillis();
        InsertingSorting.insertionSort(insertionArray);
        long endTime = System.currentTimeMillis();
        System.out.println("Insertion Sort Time: " + 
                (endTime - startTime) + " ms");

        // Selection Sort timing
        startTime = System.currentTimeMillis();
        SelectionSorting.selectionSort(selectionArray);
        endTime = System.currentTimeMillis();
        System.out.println("Selection Sort Time: " + (endTime - startTime) + " ms");

        System.out.println("----------------------------------");
    }

    // Generate random integers (1 – 100,000)
    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 100000) + 1;
        }
        return arr;
    }
}
