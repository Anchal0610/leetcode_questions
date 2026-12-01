class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int l = 0;
        int r = 0;
        int len = 0;
        int maxlen = 0;
        while(r < s.length()){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            len = r-l+1;
            maxlen = Math.max(len , maxlen);

            r++;
        }
        return maxlen;
    }
}