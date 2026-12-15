class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer>h=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        if (nums[i]==0){
        nums[i]=-1;
       } 
    }int pre=0;
    int len=0;
    int psum=0,max=0;
    h.put(0, -1);
    for(int i=0;i<nums.length;i++){
        psum=psum+nums[i];
        if(h.containsKey(psum)){
         len=i-h.get(psum);
         if(len>max){
            max=len;
         }

        }else{
        h.put(psum,i);
        }
    }
    return max;
}
}