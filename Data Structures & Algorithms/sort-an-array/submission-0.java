class Solution {
    public int[] sortArray(int[] nums) {
        int length = nums.length;
        if(length < 2){
            return nums;
        }
        mergeSort(nums, 0, length-1);
        return nums;
    }

    public void mergeSort(int[] nums, int left, int right){
        if(left==right){
            return;
        }
        int mid = left + (right-left)/2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid+1, right);
        mergeSortedArrays(nums, left, mid, right);
    }

    public void mergeSortedArrays(int[] nums,  int left, int mid, int right){
        int ans[] = new int[right -left +1];
        int i = left;
        int j = mid+1;
        int k = 0;
        while(i<=mid && j<=right){
            if(nums[i]<=nums[j]){
                ans[k] = nums[i];
                i++;
                k++;
            } else{
                ans[k] = nums[j];
                j++;
                k++;
            }
        }
        while(i<=mid){
            ans[k] = nums[i];
            i++;
            k++;
        }
        while(j<=right){
            ans[k] = nums[j];
            j++;
            k++;
        }

        for(i=left; i<=right; i++){
            nums[i] = ans[i-left];
        }
    }
}