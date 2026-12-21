// Original Array from Prefix Sums

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> ans = new ArrayList<>(presum.length);
        ans.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            ans.add(presum[i] - presum[i - 1]);
        }
        return ans;
    }
}
