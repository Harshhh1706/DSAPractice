class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int n = nums.length;
        int[] freq = new int[101];
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            freq[nums[i]]++;
        }

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < nums[i]; j++) {
                count += freq[j];
            }

            ans[i] = count;
        }

        return ans;
    }
}