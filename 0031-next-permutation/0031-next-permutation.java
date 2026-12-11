class Solution {
    public static void nextPermutation(int[] nums) {
        //Find the pivot:
        int n = nums.length;
        int i = n- 2;
        while(i >= 0 && nums[i] >=nums[i+1]){
            i--;
        }
        if(i >=0){
            int j = n-1;
            while(nums[j] <= nums[i]){
                j--;
            }
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        int left = i + 1;
        int right = nums.length - 1;

        while (left < right) {
            int temp1 = nums[left];
            nums[left] = nums[right];
            nums[right] = temp1;

            left++;
            right--;
        }
    }
}