class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0;
        int msum=0;
        for(int j=0;j<s.length();j++) {
            while(set.contains(s.charAt(j)))
 {
                   set.remove(s.charAt(i));
                   i++;

 }
         set.add(s.charAt(j));
         msum=Math.max(msum,j-i+1);
       }
       return msum;
    }
}