package Java.Quetions.BinarySearch;

public class rotatedArr2 {
    public static boolean rotatrArr(int[] nums, int tar){
        int high = nums.length -1;
        int low = 0;


        while (low <= high) {
            int mid = low + (high - low) / 2;
            if(nums[mid] == tar){
                System.out.println("true");
                return true;
            }
           if(nums[low] <= tar && nums[mid] <= tar){

           }else{

           }
        }
        System.out.println("false");
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {2,3,4};
        rotatrArr(arr, 3);
    }
}
