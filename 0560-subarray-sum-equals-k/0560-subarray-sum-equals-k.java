
class Solution {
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
}
