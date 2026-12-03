class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int l=nums[0],r=nums[nums.length-1];
        ArrayList<Integer> li=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]==l) l++;
            else{
                li.add(l);
                i--;
                l++;}
        }
        return li;
    }
}