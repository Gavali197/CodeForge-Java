package Java.Quetions.BinarySearch;

import java.util.ArrayList;

public class FindMinSorted {
       public static int findMin(ArrayList<Integer> arr) {
        int low = 0;
        for (int i = 0; i < arr.size(); i++) {
            int curr = arr.indexOf(i); 
         if(arr.indexOf(i) < arr.indexOf(i+1)){
            low = curr;
         }
        }
        return low;
        }

        public static void main(String[] args) {
        findMin(null)
        }
}
