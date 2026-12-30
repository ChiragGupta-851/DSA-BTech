class Solution {
    public int minimizeSum(int[] nums) {
        int n = nums.length;
        if(n<=3) return 0;
        Arrays.sort(nums);
        int result = Integer.MAX_VALUE;
        result = Math.min(result,nums[n-1]-nums[2]);
        result = Math.min(result,nums[n-2]-nums[1]);
        result = Math.min(result,nums[n-3]-nums[0]);
        return result;
    }
}