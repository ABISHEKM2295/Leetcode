class Solution {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);
        int f=nums[nums.length-1]*nums[nums.length-2];
        int s=nums[0]*nums[1];
        return f-s;
    }
}