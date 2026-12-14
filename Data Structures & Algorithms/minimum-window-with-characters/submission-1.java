class Solution {
    public String minWindow(String s, String t) {
        int l=0, r=0, minlen = Integer.MAX_VALUE, sIndex = -1, count=0;

        int[] hash = new int[256];

        for(int i=0;i<t.length();i++){
            hash[t.charAt(i)]++;
        }

        while(r<s.length()){
            if(hash[s.charAt(r)]>0) count++;

            hash[s.charAt(r)]--;

            while(count == t.length()) {
                if(r-l+1 < minlen) {
                    minlen = r-l+1;
                    sIndex = l;
                }
                    hash[s.charAt(l)]++;
                    if(hash[s.charAt(l)] > 0) count--;

                    l++;
                }
                r++;
            }
        

        return sIndex==-1?"":s.substring(sIndex, sIndex+minlen);
    }
}
