class Solution {
        // Rearranges nums into the next lexicographic permutation.
    public void nextPermutation(int[] nums) {
        int n = nums.length;
 
        // A single value cannot move to a different permutation.
        if (n <= 1) {
            return;
        }
 
        int pivot = n - 2;
 
        // Search for the rightmost position that can be increased.
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }
 
        // A fully non-increasing array has no greater permutation.
        if (pivot < 0) {
            Arrays.sort(nums);
            return;
        }
 
        int successor = pivot + 1;
 
        // Find the smallest suffix value greater than the pivot value.
        for (int index = pivot + 1; index < n; index++) {
            // A better successor is greater than the pivot but smaller than the current successor.
            if (nums[index] > nums[pivot] && nums[index] <= nums[successor]) {
                successor = index;
            }
        }
 
        int temporary = nums[pivot];
        nums[pivot] = nums[successor];
        nums[successor] = temporary;
 
        // Minimize the suffix after the pivot has been increased.
        Arrays.sort(nums, pivot + 1, n);
    }
}