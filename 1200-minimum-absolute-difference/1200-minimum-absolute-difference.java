class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> mad = new ArrayList<>();
        Arrays.sort(arr);
        int diff = Integer.MAX_VALUE;
        for(int i = 1; i < arr.length; i++) {
            diff = Math.min(diff, Math.abs(arr[i] - arr[i - 1]));
        }
        for(int i = 1; i < arr.length; i++) {
            if(Math.abs(arr[i] - arr[i - 1]) == diff) {
                List<Integer> lst = new ArrayList<>();
                lst.add(arr[i - 1]);
                lst.add(arr[i]);
                mad.add(lst);
            }
        }
        return mad;
    }
}