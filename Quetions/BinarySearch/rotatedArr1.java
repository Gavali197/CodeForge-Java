package Java.Quetions.BinarySearch;

public class rotatedArr1 {

    public static int rotated(int[] nums, int k){
        int low = 0;
        int high = nums.length -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if(nums[low] <= k && k <= nums[high]){
                k = mid;
            }else{
                if(low < k){
                    low = mid + 1;
                }else{
                    high = mid -1;
                }
            }
        }
        System.out.println(k);
        return k;

    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        // rotatedArr1();
        rotated(arr, 7);
    }
}
