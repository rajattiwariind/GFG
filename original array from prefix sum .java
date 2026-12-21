class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(presum[0]);
        int n = presum.length;
        
        for(int i = 1 ; i < n ; i++){
            int diff = presum[i]-presum[i-1];
            ans.add(diff);
        }
        
        return ans;
    }
}