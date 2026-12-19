package Java.Quetions.BinarySearch;

public class rotatedArr2 {
    public static boolean rotatrArr(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return true;
            }

            // Duplicate elements
            if (nums[low] == nums[mid] &&
                    nums[mid] == nums[high]) {

                low++;
                high--;

            }

            // Left half sorted
            else if (nums[low] <= nums[mid]) {

                if (nums[low] <= target &&
                        target < nums[mid]) {

                    high = mid - 1;

                } else {

                    low = mid + 1;
                }

            }

            // Right half sorted
            else {

                if (target > nums[mid] &&
                        target <= nums[high]) {

                    low = mid + 1;

                } else {

                    high = mid - 1;
                }
            }
        }

        return false;

    }

    public static void main(String[] args) {
        int[] arr = { 2, 3, 4 };
        rotatrArr(arr, 3);
    }
}
