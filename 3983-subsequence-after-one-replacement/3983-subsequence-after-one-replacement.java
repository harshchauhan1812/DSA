class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int j=0;
        int k=0;
        int n=s.length();
        int m=t.length();
        for(char ch:t.toCharArray()){
            j=Math.max(j+((j<n && s.charAt(j)==ch)?1:0),k+1);
            k+=(k<n && s.charAt(k)==ch)?1:0;
        }
        return j>=n;
    }
}