
class Solution {

    public int binary(int start, int end, int[] arr, int target) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        // Step 1: Find pivot (minimum element index)
        while (start < end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] > nums[end]) {
                start = mid + 1;
            }
            else {
                end = mid;
            }
        }

        int pivot = start;

        // Step 2: Search in appropriate sorted half
        if (target >= nums[pivot] && target <= nums[nums.length - 1]) {
            return binary(pivot, nums.length - 1, nums, target);
        }
        else {
            return binary(0, pivot - 1, nums, target);
        }
    }
}
