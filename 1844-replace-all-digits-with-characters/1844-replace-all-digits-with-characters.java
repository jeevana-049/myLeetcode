class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(int i = 0; i < s.length() - 1; i++) {
            ans += s.charAt(i);
            ans += (char) ((int) (s.charAt(i + 1) - '0') + s.charAt(i));
            i++;
        }
        if(s.length() % 2 != 0) {
            ans += s.charAt(s.length() - 1);
        }
        return ans;
    }
}