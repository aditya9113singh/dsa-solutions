// count-subarrays-with-given-sum
// https://takeuforward.org/plus/dsa/problems/count-subarrays-with-given-sum
// Status: Accepted | Time: 0.743s | Memory: 113.81 KiB

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0;
        hm.put(0,1);
        int cnt=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(hm.containsKey(sum-k)){
                cnt+=hm.get(sum-k);
            }
            if(!hm.containsKey(sum))
            hm.put(sum,1);
            else{
                hm.put(sum,hm.get(sum)+1);
            }
        }
        return cnt;
    }
}
