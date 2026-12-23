// 3-sum
// https://takeuforward.org/plus/dsa/problems/3-sum
// Status: Accepted | Time: 3.856s | Memory: 214.82 KiB

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> l=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(i>0&&nums[i]==nums[i-1])continue;
            int j=i+1;
            int k=nums.length-1;
            while(j<nums.length&&k>=0&&j<k){
            if(nums[j]+nums[k]+nums[i]==0){
                List<Integer> ll=new ArrayList<>();
                ll.add(nums[i]);
                ll.add(nums[j]);
                ll.add(nums[k]);
                l.add(ll);
                j++;k--;

            while(j<k&&nums[j]==nums[j-1])j++;

            while(j<k&&nums[k]==nums[k+1])k--;
            }

            else if(nums[j]+nums[k]+nums[i]<0)
            j++;
            else 
            k--;
            }
        }
        return l;
    }
}
