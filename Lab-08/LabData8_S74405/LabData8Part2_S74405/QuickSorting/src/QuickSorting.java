/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class QuickSorting {

    public void QuickSort(int[] inputArray) {
        if (inputArray == null || inputArray.length == 0) {
            return;
        }
        this.array = inputArray;
        length = inputArray.length;
        partition(0, length - 1);

    }
    private int array[];
    private int length;

    private void partition(int lowerIndex, int highestIndex) {
        int i = lowerIndex;
        int j = highestIndex;
        //take middle number as pivot
        int pivot = array[lowerIndex + (highestIndex - lowerIndex) / 2];
        //divide it into array
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                exchangeNumber(i, j);
                i++;
                j--;
            }
        }
        //call partition method 
        if (lowerIndex < j) {
            partition(lowerIndex, j);
        }
        if (i < highestIndex) {
            partition(i, highestIndex);
        }
    }

    private void exchangeNumber(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

}
