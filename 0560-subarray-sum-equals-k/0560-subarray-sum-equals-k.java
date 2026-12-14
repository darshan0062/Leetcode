class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>h=new HashMap<>();
        h.put(0,1);
int sum=0;
        int count=0;
        for(int i:nums){
             sum =sum+i;
            if(h.containsKey(sum-k)){
               count =count +h.get(sum-k);
            }
              if(h.containsKey(sum)){
                h.put(sum,h.get(sum)+1);
              } else{
                h.put(sum,1);
            //   } h.put(sum,h.getOrDefault(sum,0)+1);
            
        }
       
    }
     return count;
}
}
/*
1. sum = Current prefix sum (0 to current index).

2. k = Target subarray sum.

3. sum - k = Previous prefix sum we need to find.

4. If previous prefix sum exists in HashMap,
   the elements from its next index to current index
   form a subarray with sum k.

5. HashMap stores prefix sum frequencies.

6. count += h.get(sum-k) because the same
   prefix sum can occur multiple times, creating
   multiple valid subarrays.

7. Initially h.put(0,1) because a subarray
   can start from index 0.
*/
