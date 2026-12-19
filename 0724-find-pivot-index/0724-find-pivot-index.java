class Solution {
    public int pivotIndex(int[] nums) {
        int sum =0;
        int left=0;
        int right=0;
        for(int i: nums){
            sum=sum+i;
        }
        for(int i=0;i<nums.length;i++){
            right=sum-nums[i]-left;
            if(left==right){
                return i;
            }else{
                left=left+nums[i];
            }
        }
        return -1;
    }
}