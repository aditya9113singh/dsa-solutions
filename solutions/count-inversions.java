// count-inversions
// https://takeuforward.org/plus/dsa/problems/count-inversions
// Status: Accepted | Time: 0.830s | Memory: 138.89 KiB

class Solution {
    public long mergeSort(int []nums, int low, int high){
        long cnt=0;
        if(low>=high)return cnt;
        int mid=(low+high)/2;
        cnt+=mergeSort(nums, low, mid);
        cnt+=mergeSort(nums, mid+1, high);
        cnt+=merge(nums, low, mid, high);
        return cnt;
    }
    public long merge(int []nums, int low, int mid, int high){
        long cnt=0;
        int temp[]=new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k=0;
        while(i<=mid&&j<=high){
            if(nums[i]<=nums[j]){
                temp[k]=nums[i];
                k++;i++;
            }
            else{
                cnt+=(mid-i+1);
                temp[k]=nums[j];
                j++;k++;
            }
        }
        while(i<=mid){
            temp[k]=nums[i];
            i++;k++;
        }
        while(j<=high){
            temp[k]=nums[j];
            j++;k++;
        }
        for (int a = low; a <= high; a++) {
            nums[a] = temp[a - low];
        }
        return cnt;
    }
    public long numberOfInversions(int[] nums) {
        long cnt=mergeSort(nums, 0, nums.length-1);
        return cnt;
    }
}
