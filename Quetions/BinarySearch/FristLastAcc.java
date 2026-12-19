package Java.Quetions.BinarySearch;

public class FristLastAcc {
    public static int fristNum(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int frist = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                frist = mid;
                high = mid - 1;
            } else {
                if (nums[mid] < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        System.out.println(frist);
        return frist;
    }

    public static int lastNum(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int last = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                last = mid;
                low = mid + 1;
            } else {
                if (nums[mid] < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        System.out.println(last);
        return last;
    }

    public static int[] Accurances(int[] nums, int target) {

        int start = 0;
        int end = nums.length - 1;
        int frist = -1;
        int last = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                frist = mid;
                end = mid - 1;
            } else {
                if (nums[mid] < target) {
                    end = mid + 1;
                } else {
                    start = mid - 1;
                }
            }
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                last = mid;
                end = mid + 1;
            } else {
                if (nums[mid] < target) {
                    end = mid + 1;
                } else {
                    start = mid - 1;
                }
            }
        }

        return new int[] { frist, last };
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 4, 4, 5, 6 };
        fristNum(arr, 4);
        lastNum(arr, 4);
    }
}
