import java.util.*;
class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        List<int[]> pairs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            pairs.add(new int[]{heights[i], i});
        }
        pairs.sort((a, b) -> Integer.compare(b[0], a[0]));
        String[] result = new String[n];
        for (int i = 0; i < n; i++) {
            result[i] = names[pairs.get(i)[1]];
        }       
        return result;
    }
}
