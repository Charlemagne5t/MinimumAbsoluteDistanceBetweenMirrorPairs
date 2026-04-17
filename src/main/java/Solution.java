import java.util.HashMap;
import java.util.Map;

class Solution {
    public int minMirrorPairDistance(int[] nums) {
        int res = Integer.MAX_VALUE;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                res = Math.min(res, i - map.get(nums[i]));
            }

            map.put(reverse(nums[i]), i);
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }

    int reverse(int x) {
        StringBuilder sb = new StringBuilder();
        sb.append(x);
        sb = sb.reverse();
        int res = Integer.parseInt(sb.toString(), 10);

        return res;
    }
}