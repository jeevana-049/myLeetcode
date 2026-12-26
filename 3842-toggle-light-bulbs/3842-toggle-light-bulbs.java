class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> st = new HashSet<>();
        for(int i = 0; i < bulbs.size(); i++) {
            if(st.contains(bulbs.get(i))) st.remove(bulbs.get(i));
            else st.add(bulbs.get(i));
        }
        List<Integer> tlb = new ArrayList<>();
        for(int s : st) {
            tlb.add(s);
        }
        Collections.sort(tlb);
        return tlb;
    }
}