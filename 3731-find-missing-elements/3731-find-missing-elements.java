class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int l=nums[0],r=nums[nums.length-1];
        Set<Integer> s=new HashSet<>();
        ArrayList<Integer> li=new ArrayList<>();
        for(int num:nums){
            s.add(num);
        }
        for(int i=l;i<=r;i++){
            if(s.contains(i)) continue;
            else li.add(i);
        }return li;
    }
}