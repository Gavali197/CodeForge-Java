package Java.Quetions.BinarySearch;

import java.util.ArrayList;

public class FindMinSorted {
       public static int findMin(ArrayList<Integer> arr) {
        int low = 0;
        for (int i = 0; i < arr.size(); i++) {
            int curr = arr.indexOf(i); 
         if(arr.indexOf(i) < arr.indexOf(i+1)){
            low = curr;
         }
        }
        return low;
        }

        public static int CheckMin(int[] nums){
            int low = 0;
            int ans = Math.min(low, low);
            int high = nums.length - 1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if(nums[mid] <= nums[low]){
                    ans = nums[low];
                    low = mid + 1;
                }else{
                    high = mid -1;
                    ans = nums[mid];
                }
            }
        return ans;

        }

        public static void main(String[] args) {
    
        }
}
