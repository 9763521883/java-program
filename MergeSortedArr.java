class MergeSortedArr {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // pointer for nums1
        int j = n - 1;      // pointer for nums2
        int k = m + n - 1;  // pointer for final position
        
        // Merge from back to front
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4,0,0};
        int[] nums2 = {2,3};
        int m = 2;
        int n = 2;
        merge(nums1,m,nums2,n);
    }
}
