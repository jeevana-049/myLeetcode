import java.util.*;
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        List<Integer> list = new ArrayList<>();
        for(int x : arr2) {
            for(int i = 0; i < arr1.length; i++) {
                if(arr1[i] == x) {
                    list.add(x);
                    arr1[i] = -1;
                }
            }
        }
        Arrays.sort(arr1);
        for(int x : arr1) {
            if (x != -1) {
                list.add(x);
            }
        }
        for(int i = 0; i < arr1.length; i++) {
            arr1[i] = list.get(i);
        }
        return arr1;
    }
}