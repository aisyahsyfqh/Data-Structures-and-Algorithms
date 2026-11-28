/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/*
 * Name    : Nor Aisyah Syafiqah Binti Mohd Zahib
 * Program : SMSK (KMA)
 * Course  : CSF3104
 * Lab     : Lab 9
 * Date    : 29/12/2025
 */

public class TestBinarySearch {
    public static void main(String[] args) {
        BinarySearch search = new BinarySearch();
        int arr[] = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;

        // Test iterative binary search
        int resultIter = search.binarySearch(arr, 0, arr.length - 1, target);
        if (resultIter != -1)
            System.out.println("Iterative: Element " + target + " found at index: " + resultIter);
        else
            System.out.println("Iterative: Element not found.");

        // Test recursive binary search
        int resultRec = search.recursivebinarySearch(arr, 0, arr.length - 1, target);
        if (resultRec != -1)
            System.out.println("Recursive: Element " + target + " found at index: " + resultRec);
        else
            System.out.println("Recursive: Element not found.");
    }
}
