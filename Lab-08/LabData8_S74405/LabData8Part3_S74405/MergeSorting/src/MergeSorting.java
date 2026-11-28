/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class MergeSorting {

    // MergeSort main method
    public void MergeSorting(int A[], int l, int r) {
        if (l < r) {
            int m = (l + r) / 2; // find middle point
            MergeSorting(A, l, m);      // sort first half
            MergeSorting(A, m + 1, r);  // sort second half
            Msort(A, l, m, r);          // merge sorted halves
        }
    }

    // Merge two sorted
    public void Msort(int A[], int l, int m, int r) {
        // find sizes of subarrays to merge
        int m1 = m - l + 1;
        int m2 = r - m;

        // create temporary arrays
        int L[] = new int[m1];
        int R[] = new int[m2];

        // copy data to temporary arrays
        for (int i = 0; i < m1; i++)
            L[i] = A[l + i];
        for (int z = 0; z < m2; z++)
            R[z] = A[m + 1 + z];

        // merge temporary arrays
        int i = 0, z = 0;
        int k = l;
        while (i < m1 && z < m2) {
            if (L[i] <= R[z]) {
                A[k] = L[i];
                i++;
            } else {
                A[k] = R[z];
                z++;
            }
            k++;
        }

        // copy remaining elements of L[]
        while (i < m1) {
            A[k] = L[i];
            i++;
            k++;
        }

        // copy remaining elements of R[]
        while (z < m2) {
            A[k] = R[z];
            z++;
            k++;
        }
    }
}
