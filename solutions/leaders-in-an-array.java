import java.util.*;
class Solution {
    public List<Integer> leaders(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        int max=nums[nums.length-1];
        a.add(nums[nums.length-1]);
        for (int i=nums.length-2;i>=0;i--){
            if(nums[i]>max){
                max=nums[i];
                a.add(nums[i]);
            }
        }
        return a.rev();
    }
}
