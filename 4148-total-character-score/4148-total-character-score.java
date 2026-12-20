class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> mp = new HashMap<>();
        int cs = 0;
        for(int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }
        for(int i = 0; i < chars.length(); i++) {
            char ch = chars.charAt(i);
            if(mp.containsKey(ch)) {
                cs += mp.get(ch) >= limits[i] ? limits[i] : mp.get(ch);
            }
        }
        return cs;
    }
}