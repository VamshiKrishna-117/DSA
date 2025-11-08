package Sorting;
import java.util.Arrays;
public class SelectionSort {

    public static void SortArray(int[] arr){

        int size = arr.length;;

        for(int i=0; i<size; i++){
            
            // Assume the current position holds
            // the minimum element
            int min_val = i;

 // Iterate through the unsorted portion
            // to find the actual minimum
            for(int j=i+1; j<size; j++){
                if(arr[j] < arr[min_val]){

                    min_val = j;
                }
            }
            
            // Move minimum element to its
            // correct position
            int temp = arr[i];
            arr[i] = arr[min_val];
            arr[min_val] = temp;
        }
    }

    public static void PrintArr(int[] arr){

            
                System.out.println(Arrays.toString(arr));
            
        }

    public static void main(String[ ] args){
        int arr[] = {26, 19, 53, 15, 11};

        System.out.print("Original array: ");
        PrintArr(arr);

        SortArray(arr);

        System.out.print("Sorted array: ");
        PrintArr(arr);

    }
}
