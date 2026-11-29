class Solution {
    public String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }
    public int findMirrorException(int[] nums) {
        List<Integer> lst = new ArrayList<>();
        List<Integer> cpy = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) cpy.add(nums[i]);
        for(int i = 0; i < nums.length; i++) {
            if(!lst.contains(nums[i])) lst.add(nums[i]);
        }
        for(int i = 0; i < lst.size(); i++) {
            int val = lst.get(i);
            String s = Integer.toString(val);
            String rev = reverse(s);
            int ans = Integer.parseInt(rev);
            if(!cpy.contains(ans)) return val;
        }
        return -1;
    }
}