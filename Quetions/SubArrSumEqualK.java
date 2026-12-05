package Java.Quetions;

import java.util.HashMap;

public class SubArrSumEqualK {

    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> mpp = new HashMap<>();

        mpp.put(0, 1);

        int prefix = 0;
        int cnt = 0;

        for (int i = 0; i < nums.length; i++) {

            prefix += nums[i];

            int remove = prefix - k;

            cnt += mpp.getOrDefault(remove, 0);

            mpp.put(prefix, mpp.getOrDefault(prefix, 0) + 1);
        }

        return cnt;
    }
    
    public static int countSubArr(int[] nums, int k){
        if(nums.length == 0){
            return 0;
        }

        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            int curr = 0;
            for(int j = i; j<nums.length; j++){
                curr +=nums[j];
                if(curr == k){
                    sum++;
                }
                
            }
        }
        return sum;
    }
    
    public static void main(String[] args) {
         int[] nums = {1, 2, 3};
        int k = 3;

        System.out.println(countSubArr(nums, k));
    }
}
