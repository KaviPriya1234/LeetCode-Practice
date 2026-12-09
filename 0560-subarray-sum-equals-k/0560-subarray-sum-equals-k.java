class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            nums[i] = sum;
        }

        for (int start = 0; start < nums.length; start++) {
            for (int end = start; end < nums.length; end++) {
                if (start == 0 && nums[end] == k) {
                    count++;
                }
                else if (start > 0 && nums[end] - nums[start - 1] == k) {
                    count++;
                }
            }
        }

        return count;
    }
}
