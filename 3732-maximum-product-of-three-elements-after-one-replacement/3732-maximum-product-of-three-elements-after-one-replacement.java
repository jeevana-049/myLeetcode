class Solution {
    public long maxProduct(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] < 0) {
                nums[i] = - nums[i];
            }
        }
        Arrays.sort(nums);
        long a = nums[nums.length - 1];
        long b = nums[nums.length - 2];
        long ans = a * b * 100000;
        return ans;
    }
}