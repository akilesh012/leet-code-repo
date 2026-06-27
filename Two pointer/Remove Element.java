class Solution {
    public int removeElement(int[] nums, int val) {
        int pos=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                int t=nums[i];
                nums[pos]=nums[i];
                nums[i]=t;
                pos++;
            }
        }
        return pos;
    }
}