/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class SelectionSorting {

    public static void selectionSort(int array[]) {
        int a = array.length;

        for (int i = 0; i < a - 1; i++) {
            int minimum_index = i;

            for (int j = i + 1; j < a; j++) {
                if (array[j] < array[minimum_index]) {
                    minimum_index = j;
                }
            }

            int temp = array[minimum_index];
            array[minimum_index] = array[i];
            array[i] = temp;
        }
    }
}
