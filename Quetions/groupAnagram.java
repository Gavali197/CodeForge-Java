package Java.Quetions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class groupAnagram {
    public List<List<String>> groupAnagramsList(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int freq : count) {
                sb.append('@').append(freq);
            }

            String key = sb.toString();
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        groupAnagram solver = new groupAnagram();
        String[] sample = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(solver.groupAnagramsList(sample));
    }
}