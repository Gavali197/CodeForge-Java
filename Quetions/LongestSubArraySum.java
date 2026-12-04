package Java.Quetions;

public class LongestSubArraySum {
    public static int longestSubarrayNonNegative(int[] nums, int k) {
        int left = 0;
        long currentSum = 0L;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            while (currentSum > k && left <= right) {
                currentSum -= nums[left];
                left++;
            }

            if (currentSum == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        return maxLen;
    }
}   
        
    
    public static void main(String[] args) {
        
    }
}
