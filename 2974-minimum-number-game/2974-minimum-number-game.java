class Solution {
    public int[] numberGame(int[] nums) {
        //int[] arr = new int[nums.length];
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i += 2) {
            int temp = nums[i + 1];
            nums[i + 1] = nums[i];
            nums[i] = temp;
        }
        return nums;
    }
}