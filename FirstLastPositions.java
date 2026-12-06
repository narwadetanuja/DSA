
class Solution {

    static int search(int[] arr, int target, boolean findStart) {

        int start = 0;
        int end = arr.length - 1;

        int ans = -1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            }
            else if (target > arr[mid]) {
                start = mid + 1;
            }
            else {
                ans = mid;

                if (findStart) {
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
        }

        return ans;
    }

    public int[] searchRange(int[] nums, int target) {

        int first = search(nums, target, true);
        int last = search(nums, target, false);

        return new int[]{first, last};
    }
}
