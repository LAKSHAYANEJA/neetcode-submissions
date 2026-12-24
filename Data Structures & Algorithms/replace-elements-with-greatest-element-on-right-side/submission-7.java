class Solution {
    public int[] replaceElements(int[] arr) {
        int[] ans = new int[arr.length];
        ans[arr.length-1] = -1;
        int maxRight = 0;
        
       for(int i=arr.length-2;i>=0;i--){
        maxRight = Math.max(maxRight, arr[i+1]);
        ans[i] = maxRight;
       }
       return ans;
    }
}