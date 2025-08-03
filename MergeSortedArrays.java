import java.util.Arrays;

public class MergeSortedArrays {
    
    public static void main(String[] args) {
        int[] array1 = {1, 8, 3, 6};
        int[] array2 = {2, 0, 4, 9};
        
        int[] mergedArray = mergeSortedArrays(array1, array2);
        
        // Print the merged sorted array
        System.out.println(Arrays.toString(mergedArray));
    }

    public static int[] mergeSortedArrays(int[] array1, int[] array2) {
        // Sort both arrays
        Arrays.sort(array1);
        Arrays.sort(array2);
        
        // Create a new array to hold the merged result
        int[] mergedArray = new int[array1.length + array2.length];
        
        // Merge the two sorted arrays
        int i = 0, j = 0, k = 0;
        while (i < array1.length && j < array2.length) {
            if (array1[i] < array2[j]) {
                mergedArray[k++] = array1[i++];
            } else {
                mergedArray[k++] = array2[j++];
            }
        }
        
        // Copy remaining elements of array1, if any
        while (i < array1.length) {
            mergedArray[k++] = array1[i++];
        }
        
        // Copy remaining elements of array2, if any
        while (j < array2.length) {
            mergedArray[k++] = array2[j++];
        }
        
        return mergedArray;
    }
}

