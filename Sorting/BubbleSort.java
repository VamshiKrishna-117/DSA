package Sorting;
import java.util.Arrays;

public class BubbleSort{

    public static void sort(int[] nums){

        System.out.println("after sorting");
        
            System.out.print(Arrays.toString(nums));

        System.out.println();
    }
    public static void main (String[] args){

        int nums[] = {7,3,5,8,2,1};
        int size = nums.length;
        int temp =0;

            for(int i=0; i<size-1; i++){
            for(int j=0; j<size-i-1; j++){
                if (nums[j] > nums[j+1]){

                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                } 
            }
            System.out.println("sorted one element");
            System.out.println(Arrays.toString(nums));
        }
        sort(nums);
    }
    
}
