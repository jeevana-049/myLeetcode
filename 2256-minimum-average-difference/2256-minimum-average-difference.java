
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] p = new long[nums.length];
        long[] s = new long[nums.length];
        p[0] = nums[0];
        for(int i = 1; i < nums.length; i++) p[i] = p[i - 1] + nums[i];
        s[nums.length - 1] = 0;
        for(int i = nums.length - 2; i >= 0; i--) s[i] = nums[i + 1] + s[i + 1];
        int idx = -1;
        long min = Long.MAX_VALUE;
        for(int i = 0; i < nums.length; i++) {
            long val;
            if(i == nums.length - 1) val = p[i] / (i + 1);
            else
                val = Math.abs((p[i] / (i + 1)) - (s[i] / (nums.length - i - 1)));
            if(val < min) {
                min = val;
                idx = i;
            }
        }
        return idx;
    }
}