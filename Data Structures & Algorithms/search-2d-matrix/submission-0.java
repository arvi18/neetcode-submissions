class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            int[] row = matrix[i];
            if (search(row, target)) {
                return true;
            }
        }
        return false;
    }

    public boolean search(int[] nums, int target) {
        int l = 0, r = nums.length -1, m;
        while (l <= r) {
            m = l + (r-l) / 2;
            if (nums[m] > target) {
                r = m - 1;
            } else if (nums[m] < target) {
                l = m + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}
