package Java.Quetions;

import java.util.HashMap;

/**
 * LarSubArrSumZero
 */
public class LarSubArrSumZero {

    public static int countSubArrWithZero(int[] arr){

        HashMap<Integer, Integer>map = new HashMap<>();
        int cnt = 0;
        int prefix = 0;

        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];   //this is way to take prefix count
            System.out.print(prefix + " ");
            if(prefix == 0){
                cnt = i + 1;
            }else{
                 if (map.containsKey(prefix))
                {
                cnt = Math.max(cnt, i - map.get(prefix));
                }
                else
                {
                    map.put(prefix, i);
                }
            }
        }
        System.out.print(cnt);
        return cnt;
    }
    public static void main(String[] args) {
        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};
        countSubArrWithZero(arr);
    }
}