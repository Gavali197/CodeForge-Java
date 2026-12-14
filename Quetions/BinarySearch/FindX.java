    package Java.Quetions.BinarySearch;

    public class FindX {
        public static int search(int[] nums, int target) {
            int low = 0;
            int high = nums.length - 1;
            int cnt = 0;
            
            while (low <= high) {
                int mid = low + (high - low) / 2;
                
                cnt = mid;
                if(nums[mid] == target){
                    System.out.println(mid);
                    return cnt;
                }else{
                    if(nums[mid] < target){
                        low = mid + 1;
                    }else{
                        high = mid - 1;
                    }
                }
            }
            // System.out.println(cnt);
            return cnt;
        }
        public static void main(String[] args) {
            int[] arr = {-1,0,3,5,9,12};
            search(arr, 9);
        }
    }
