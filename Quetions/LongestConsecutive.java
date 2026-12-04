package Java.Quetions;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
    public static int countConsecutive(int[] nums){
        if(nums.length == 0){
        return 0;
        }

        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {

            
            numSet.add(num);
        }

        int longestCon = 0;

        for (int num : numSet) {
            if(!numSet.contains(num -1)){
                int currNum = num;
                int currStrike = 1;
            
                while (numSet.contains(currStrike + 1)) {
                    currNum++;
                    currStrike++;
                }

                longestCon = Math.max(longestCon, currStrike);
            }
        }
        System.out.println(longestCon);
        return longestCon;

    }
    public static void main(String[] args) {
       int[] arr = {16, 18, 17, 1, 2, 3, 5};
        countConsecutive(arr);
    }
}
