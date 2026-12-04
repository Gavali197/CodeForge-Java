package Java.Quetions;

public class LongestSubArraySum {
    public static int longestSubarrayNonNegative(int[] nums, int k) {
        int left = 0;
        long currNum = 0L;
        int maxLen = 0;

        for(int right = 0; right < nums.length; right++){
            currNum+=nums[right];

            while (currNum > k && left <= right) {
                currNum -= nums[left];
                left++;
            }

            if(currNum == k){
                maxLen = Math.max(maxLen, right-left + 1);
            }
        }
        System.out.println(maxLen);
        return maxLen;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, 9};
        longestSubarrayNonNegative(arr, 15);
    }
}
