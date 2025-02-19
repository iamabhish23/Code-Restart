class Solution {
    public int lengthOfLongestSubstring(String s) {
        int length = s.length();
        int start = 0;
        HashSet<Character> set = new HashSet();
        int ans = 0;
        for(int i = 0; i<length; i++){

            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(start));
                start++;
            }

            set.add(s.charAt(i));
            ans = Math.max(ans, i-start+1);

        }
        return ans;
        
    }
}
