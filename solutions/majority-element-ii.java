// majority-element-ii
// https://takeuforward.org/plus/dsa/problems/majority-element-ii
// Status: Accepted | Time: 0.595s | Memory: 109.14 KiB

class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        List<Integer> l=new ArrayList<>();
        int el1=Integer.MIN_VALUE;
        int el2=Integer.MIN_VALUE;
        int cnt1=0;
        int cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(cnt1==0&&el2!=nums[i]){
                el1=nums[i];
                cnt1++;
            }
            else if(cnt2==0&&el1!=nums[i]){
                el2=nums[i];
                cnt2++;
            }
            else if(nums[i]==el1)cnt1++;
            else if(nums[i]==el2)cnt2++;
            else{
                cnt1--;cnt2--;
            }
        }
        cnt1=0;
        cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==el1)cnt1++;
            else if(nums[i]==el2)cnt2++;
        }
        if(cnt1>nums.length/3)l.add(el1);
        if(cnt2>nums.length/3)l.add(el2);
        return l;
    }
}
